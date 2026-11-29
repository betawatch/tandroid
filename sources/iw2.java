// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class iw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iw2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0568  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ow2 ow2Var;
        int i2;
        SQLiteCursor sQLiteCursor;
        boolean z;
        String str;
        TLRPC.User user;
        int i3;
        SQLiteCursor sQLiteCursor2;
        int i4;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        int i5 = 3;
        SQLiteCursor sQLiteCursor3 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        SQLiteCursor sQLiteCursor4 = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                rw2 rw2Var = (rw2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                boolean z2 = false;
                for (int i7 = 0; i7 < updates.users.size(); i7++) {
                    TLRPC.User user3 = updates.users.get(i7);
                    if (user3.contact && (ow2Var = (ow2) rw2Var.a0.get(user3.phone)) != null) {
                        String a = ow2.a(ow2Var.i, ow2Var.j);
                        String a2 = ow2.a(user2.first_name, user2.last_name);
                        if (ow2Var.m == null) {
                            ow2Var.m = user2;
                            if (!a.equals(a2)) {
                                ArrayList arrayList = (ArrayList) rw2Var.c0.get(a2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    rw2Var.c0.put(a2, arrayList);
                                    rw2Var.d0.add(a2);
                                }
                                arrayList.add(ow2Var);
                                ArrayList arrayList2 = (ArrayList) rw2Var.c0.get(a);
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < size) {
                                            Object obj = arrayList2.get(i8);
                                            i8++;
                                            if (obj instanceof ow2) {
                                                ow2 ow2Var2 = (ow2) obj;
                                                if (ow2Var2.a == ow2Var.a) {
                                                    if (arrayList2.remove(ow2Var2) && arrayList2.isEmpty()) {
                                                        rw2Var.c0.remove(a);
                                                        rw2Var.d0.remove(a);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                    if (user3.contact && rw2Var.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = user3.id;
                        rw2Var.f0.add(tL_contact);
                        rw2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                rw2Var.d(true);
                if (z2) {
                    i = 0;
                    rw2Var.E(rw2Var.c0, rw2Var.d0, rw2Var.e0, false);
                } else {
                    i = 0;
                }
                rw2Var.getNotificationCenter().k(25, new Object[i]);
                return;
            case 1:
                rw2 rw2Var2 = (rw2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (vector.objects.isEmpty()) {
                    i2 = 1;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<T> arrayList4 = vector.objects;
                    int size2 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList4.get(i9);
                        i9++;
                        TLRPC.TL_user tL_user = new TLRPC.TL_user();
                        TLRPC.TL_contactStatus tL_contactStatus = (TLRPC.TL_contactStatus) obj2;
                        if (tL_contactStatus != null) {
                            TLRPC.UserStatus userStatus = tL_contactStatus.status;
                            if (userStatus instanceof TLRPC.TL_userStatusRecently) {
                                userStatus.expires = userStatus.by_me ? -1000 : -100;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastWeek) {
                                userStatus.expires = userStatus.by_me ? -1001 : -101;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastMonth) {
                                userStatus.expires = userStatus.by_me ? -1002 : -102;
                            }
                            TLRPC.User Y1 = rw2Var2.getMessagesController().Y1(Long.valueOf(tL_contactStatus.user_id));
                            if (Y1 != null) {
                                Y1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList3.add(tL_user);
                        }
                    }
                    i2 = 1;
                    rw2Var2.getMessagesStorage().m2(arrayList3, true);
                }
                op7 notificationCenter = rw2Var2.getNotificationCenter();
                int i10 = ye7.t5;
                Object[] objArr = new Object[i2];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 2:
                ae1 ae1Var = (ae1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                d03 d03Var = (d03) ae1Var.f;
                d03Var.getClass();
                try {
                    ((bj4) d03Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = d03Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 3:
                job jobVar = (job) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                wqb wqbVar = (wqb) this.d;
                jobVar.setText(charSequence);
                asb.X(jobVar.getTextView(), brb.B6, wqbVar);
                return;
            case 4:
                bl3 bl3Var = (bl3) this.b;
                gj1 gj1Var = (gj1) this.c;
                e eVar = (e) this.d;
                bl3Var.removeSelfFromStack();
                gj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 5:
                bl3 bl3Var2 = (bl3) this.b;
                al3 al3Var = (al3) this.c;
                int length = ((Object[]) this.d).length;
                bl3Var2.O4(al3Var);
                ok3 ok3Var = bl3Var2.A0;
                if (ok3Var == null || ok3Var.getVisibility() != 0) {
                    return;
                }
                bl3Var2.A0.d();
                return;
            case 6:
                rk3 rk3Var = (rk3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ee7 ee7Var = (ee7) this.d;
                boolean z3 = zArr[0];
                bl3 bl3Var3 = rk3Var.b;
                if (z3) {
                    bl3Var3.presentFragment(new nf4(ee7Var, null));
                    return;
                } else {
                    eg4.b1(bl3Var3, ee7Var, null);
                    return;
                }
            case 7:
                sl3 sl3Var = (sl3) this.b;
                nh7 nh7Var = (nh7) this.c;
                rl3 rl3Var = (rl3) this.d;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = nh7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    arrayList6.add(Long.valueOf(queryFinalized.longValue(0)));
                                    j = Math.max(j, queryFinalized.longValue(1));
                                    str = queryFinalized.stringValue(2);
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        fd4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        hm.c3(new ic7((Object) sl3Var, (Object) arrayList5, j, (Object) str, (Object) rl3Var, (byte) 6));
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sQLiteCursor = queryFinalized;
                            z = true;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList k0 = nh7Var.k0(arrayList6);
                    int size3 = arrayList6.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = arrayList6.get(i11);
                        i11++;
                        long longValue = ((Long) obj3).longValue();
                        int size4 = k0.size();
                        int i12 = i6;
                        while (true) {
                            if (i6 < size4) {
                                Object obj4 = k0.get(i6);
                                int i13 = i6 + 1;
                                user = (TLRPC.User) obj4;
                                if (user != null) {
                                    i3 = i13;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    i3 = i13;
                                }
                                i6 = i3;
                            } else {
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList5.add(user);
                        }
                        i6 = i12;
                    }
                    queryFinalized.dispose();
                } catch (Exception e4) {
                    e = e4;
                    z = true;
                    str = null;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                hm.c3(new ic7((Object) sl3Var, (Object) arrayList5, j, (Object) str, (Object) rl3Var, (byte) 6));
                return;
            case 8:
                an3 an3Var = (an3) this.b;
                HashSet hashSet = (HashSet) this.c;
                qm3 qm3Var = (qm3) this.d;
                int i14 = an3Var.t0;
                ye7 t1 = ye7.t1(i14);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? t1.Q : t1.P;
                    nh7 a0 = nh7.a0(i14);
                    try {
                        sQLiteDatabase = a0.b;
                    } catch (Exception e5) {
                        e = e5;
                        sQLiteCursor2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    if (booleanValue) {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT outbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        try {
                            try {
                            } catch (Exception e6) {
                                e = e6;
                                a0.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                i4 = 0;
                                concurrentHashMap.put(l, Integer.valueOf(i4));
                            }
                            if (sQLiteCursor2.next()) {
                                i4 = sQLiteCursor2.intValue(0);
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i4));
                            }
                            i4 = 0;
                            sQLiteCursor2.dispose();
                            concurrentHashMap.put(l, Integer.valueOf(i4));
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteCursor3 = sQLiteCursor2;
                            if (sQLiteCursor3 != null) {
                                sQLiteCursor3.dispose();
                            }
                            throw th;
                        }
                    } else {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT last_mid, inbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        if (sQLiteCursor2.next()) {
                            int intValue = sQLiteCursor2.intValue(0);
                            int intValue2 = sQLiteCursor2.intValue(1);
                            if (intValue2 <= intValue) {
                                i4 = intValue2;
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i4));
                            }
                        }
                        i4 = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i4));
                    }
                }
                hm.c3(qm3Var);
                return;
            case 9:
                ((ym3) this.b).a((zj6) this.d, (ArrayList) this.c);
                return;
            case 10:
                kn3 kn3Var = (kn3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                in3 in3Var = (in3) this.d;
                kn3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                kn3Var.b();
                in3Var.c(null, null);
                return;
            case 11:
                io3 io3Var = (io3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                io3Var.getClass();
                DictationAsr.d0(str4, str5);
                io3Var.D(str4);
                return;
            case 12:
                io3 io3Var2 = (io3) this.b;
                String str6 = (String) this.c;
                jn3 jn3Var = (jn3) this.d;
                if (io3Var2.r == 4) {
                    io3Var2.J(3);
                    io3Var2.y(str6);
                    io3Var2.w.e(jn3Var.a(), false);
                    io3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 13:
                cq3 cq3Var = (cq3) this.b;
                Runnable runnable = (Runnable) this.c;
                bq3 bq3Var = (bq3) this.d;
                cq3Var.getClass();
                runnable.run();
                Utilities.e.c(new ye3(cq3Var, bq3Var, (byte) 23));
                return;
            case 14:
                sr3 sr3Var = (sr3) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = sr3Var.H;
                arrayList9.clear();
                arrayList9.addAll(arrayList7);
                ArrayList arrayList10 = sr3Var.I;
                arrayList10.clear();
                arrayList10.addAll(arrayList8);
                return;
            case 15:
                us3 us3Var = (us3) this.b;
                ((vs3) this.c).i(us3Var.a, us3Var.b, (Exception) this.d);
                return;
            case 16:
                us3 us3Var2 = (us3) this.b;
                ((vs3) this.c).N(us3Var2.a, us3Var2.b, (yk2) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 18:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 19:
                ((yw3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (s67) this.d);
                return;
            case 20:
                tx3 tx3Var = (tx3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList11 = tx3Var.w;
                ux3 ux3Var = tx3Var.O;
                ArrayList arrayList12 = tx3Var.s;
                if (TextUtils.equals(str7, tx3Var.I)) {
                    tx3Var.y = 0;
                    arrayList12.clear();
                    arrayList11.clear();
                    tx3Var.E.clear();
                    tx3Var.n.clear();
                    tx3Var.y++;
                    arrayList12.add(null);
                    arrayList11.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList12.addAll(tL_messages_stickers.stickers);
                        tx3Var.y = tL_messages_stickers.stickers.size() + tx3Var.y;
                    }
                    tx3Var.J = tx3Var.I;
                    tx3Var.f();
                    jx3 jx3Var = ux3Var.b;
                    int i15 = jx3.q3;
                    jx3Var.B1(0, 0);
                    ux3Var.f.c(false);
                    ux3Var.e.n(false);
                    return;
                }
                return;
            case 21:
                vk0 vk0Var = (vk0) this.b;
                ene eneVar = (ene) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    zo4 a3 = jle.a(vk0Var.a);
                    if (a3 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    yo4 yo4Var = (yo4) a3.a;
                    synchronized (yo4Var.c) {
                        try {
                            yo4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a3.a.b(new oy3(eneVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    eneVar.a(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 22:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    firebaseMessagingService.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 23:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                ie ieVar = (ie) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList13 = ExternalActionActivity.y;
                try {
                    ieVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ie u0 = jk.u0(externalActionActivity, nd6.M0(2131743443, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new hg(externalActionActivity, tL_error, (byte) 9));
                        } else {
                            externalActionActivity.setResult(1, new Intent().putExtra("error", tL_error.text));
                            externalActionActivity.finish();
                        }
                    } else if ("BOT_INVALID".equals(tL_error.text) || "PUBLIC_KEY_REQUIRED".equals(tL_error.text) || "PUBLIC_KEY_INVALID".equals(tL_error.text) || "SCOPE_EMPTY".equals(tL_error.text) || "PAYLOAD_EMPTY".equals(tL_error.text)) {
                        externalActionActivity.setResult(1, new Intent().putExtra("error", tL_error.text));
                        externalActionActivity.finish();
                    } else {
                        externalActionActivity.setResult(0);
                        externalActionActivity.finish();
                    }
                    return;
                } catch (Exception e7) {
                    fd4.g(e7, true);
                    return;
                }
            case 24:
                nh7 nh7Var2 = (nh7) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                s7c s7cVar = (s7c) this.d;
                ArrayList arrayList15 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = nh7Var2.b;
                        ArrayList arrayList16 = new ArrayList();
                        int size5 = arrayList14.size();
                        int i16 = 0;
                        while (i16 < size5) {
                            Object obj5 = arrayList14.get(i16);
                            i16++;
                            arrayList16.add(Long.valueOf(((s94) obj5).b));
                            arrayList15.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList16) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i17 = -1;
                                    while (i6 < arrayList14.size()) {
                                        if (TLdeserialize.hash == ((s94) arrayList14.get(i6)).b) {
                                            i17 = i6;
                                        }
                                        i6++;
                                    }
                                    if (i17 >= 0 && i17 < arrayList15.size()) {
                                        arrayList15.set(i17, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e8) {
                        fd4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    hm.c3(new lx3(s7cVar, arrayList15, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 25:
                jc4 jc4Var = (jc4) this.b;
                int[] iArr = (int[]) this.c;
                ac4 ac4Var = (ac4) this.d;
                jc4Var.l = null;
                jc4Var.k = true;
                int i18 = iArr[0] - 1;
                iArr[0] = i18;
                if (i18 == 0) {
                    ac4Var.run();
                    return;
                }
                return;
            case 26:
                kc4 kc4Var = (kc4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (kc4Var.Y != 3 || kc4Var.z) {
                    fileArr[0] = kc4Var.J0;
                } else {
                    fileArr[0] = kc4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 27:
                ad4 ad4Var = (ad4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj6 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = ke4.I;
                } else {
                    Integer num = (Integer) ke4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        i5 = num.intValue();
                    }
                }
                ad4Var.Y(document, null, null, null, null, obj6, null, 0L, i5, ad4.N, 0L, false, 0);
                return;
            case 28:
                ad4 ad4Var2 = (ad4) this.b;
                cd4 cd4Var = (cd4) this.c;
                kc4 kc4Var2 = (kc4) this.d;
                if (((ArrayList) cd4Var.d).remove(kc4Var2)) {
                    ad4Var2.w.remove(kc4Var2.r);
                    cd4Var.b(kc4Var2.j);
                    return;
                }
                return;
            default:
                ld4 ld4Var = (ld4) this.b;
                File file = (File) this.c;
                kd4 kd4Var = (kd4) this.d;
                ld4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = ld4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, kd4Var.a);
                        sQLitePreparedStatement.bindInteger(3, kd4Var.b);
                        sQLitePreparedStatement.bindInteger(4, kd4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        fd4.g(e9, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th8) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th8;
                }
        }
    }
}
