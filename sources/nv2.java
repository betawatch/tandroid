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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nv2(Object obj, Object obj2, Object obj3, byte b) {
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
        tv2 tv2Var;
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
                wv2 wv2Var = (wv2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                boolean z2 = false;
                for (int i7 = 0; i7 < updates.users.size(); i7++) {
                    TLRPC.User user3 = updates.users.get(i7);
                    if (user3.contact && (tv2Var = (tv2) wv2Var.a0.get(user3.phone)) != null) {
                        String a = tv2.a(tv2Var.i, tv2Var.j);
                        String a2 = tv2.a(user2.first_name, user2.last_name);
                        if (tv2Var.m == null) {
                            tv2Var.m = user2;
                            if (!a.equals(a2)) {
                                ArrayList arrayList = (ArrayList) wv2Var.c0.get(a2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    wv2Var.c0.put(a2, arrayList);
                                    wv2Var.d0.add(a2);
                                }
                                arrayList.add(tv2Var);
                                ArrayList arrayList2 = (ArrayList) wv2Var.c0.get(a);
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < size) {
                                            Object obj = arrayList2.get(i8);
                                            i8++;
                                            if (obj instanceof tv2) {
                                                tv2 tv2Var2 = (tv2) obj;
                                                if (tv2Var2.a == tv2Var.a) {
                                                    if (arrayList2.remove(tv2Var2) && arrayList2.isEmpty()) {
                                                        wv2Var.c0.remove(a);
                                                        wv2Var.d0.remove(a);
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
                    if (user3.contact && wv2Var.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = user3.id;
                        wv2Var.f0.add(tL_contact);
                        wv2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                wv2Var.d(true);
                if (z2) {
                    i = 0;
                    wv2Var.E(wv2Var.c0, wv2Var.d0, wv2Var.e0, false);
                } else {
                    i = 0;
                }
                wv2Var.getNotificationCenter().k(25, new Object[i]);
                return;
            case 1:
                wv2 wv2Var2 = (wv2) this.b;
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
                            TLRPC.User X1 = wv2Var2.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList3.add(tL_user);
                        }
                    }
                    i2 = 1;
                    wv2Var2.getMessagesStorage().m2(arrayList3, true);
                }
                lq7 notificationCenter = wv2Var2.getNotificationCenter();
                int i10 = ef7.s5;
                Object[] objArr = new Object[i2];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 2:
                bd1 bd1Var = (bd1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                iz2 iz2Var = (iz2) bd1Var.f;
                iz2Var.getClass();
                try {
                    ((zi4) iz2Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = iz2Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 3:
                fpb fpbVar = (fpb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                trb trbVar = (trb) this.d;
                fpbVar.setText(charSequence);
                vsb.X(fpbVar.getTextView(), xrb.B6, trbVar);
                return;
            case 4:
                gk3 gk3Var = (gk3) this.b;
                ii1 ii1Var = (ii1) this.c;
                e eVar = (e) this.d;
                gk3Var.removeSelfFromStack();
                ii1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 5:
                gk3 gk3Var2 = (gk3) this.b;
                fk3 fk3Var = (fk3) this.c;
                int length = ((Object[]) this.d).length;
                gk3Var2.N4(fk3Var);
                tj3 tj3Var = gk3Var2.A0;
                if (tj3Var == null || tj3Var.getVisibility() != 0) {
                    return;
                }
                gk3Var2.A0.d();
                return;
            case 6:
                wj3 wj3Var = (wj3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ke7 ke7Var = (ke7) this.d;
                boolean z3 = zArr[0];
                gk3 gk3Var3 = wj3Var.b;
                if (z3) {
                    gk3Var3.presentFragment(new mf4(ke7Var, null));
                    return;
                } else {
                    dg4.b1(gk3Var3, ke7Var, null);
                    return;
                }
            case 7:
                xk3 xk3Var = (xk3) this.b;
                uh7 uh7Var = (uh7) this.c;
                wk3 wk3Var = (wk3) this.d;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = uh7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        ed4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        hl.d3(new nc7((Object) xk3Var, (Object) arrayList5, j, (Object) str, (Object) wk3Var, (byte) 6));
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
                    ArrayList k0 = uh7Var.k0(arrayList6);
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
                hl.d3(new nc7((Object) xk3Var, (Object) arrayList5, j, (Object) str, (Object) wk3Var, (byte) 6));
                return;
            case 8:
                fm3 fm3Var = (fm3) this.b;
                HashSet hashSet = (HashSet) this.c;
                vl3 vl3Var = (vl3) this.d;
                int i14 = fm3Var.t0;
                ef7 s1 = ef7.s1(i14);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.Q : s1.P;
                    uh7 a0 = uh7.a0(i14);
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
                hl.d3(vl3Var);
                return;
            case 9:
                ((dm3) this.b).a((ik6) this.d, (ArrayList) this.c);
                return;
            case 10:
                pm3 pm3Var = (pm3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                nm3 nm3Var = (nm3) this.d;
                pm3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                pm3Var.b();
                nm3Var.c(null, null);
                return;
            case 11:
                on3 on3Var = (on3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                on3Var.getClass();
                DictationAsr.e0(str4, str5);
                on3Var.D(str4);
                return;
            case 12:
                on3 on3Var2 = (on3) this.b;
                String str6 = (String) this.c;
                om3 om3Var = (om3) this.d;
                if (on3Var2.r == 4) {
                    on3Var2.J(3);
                    on3Var2.y(str6);
                    on3Var2.w.e(om3Var.a(), false);
                    on3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 13:
                ip3 ip3Var = (ip3) this.b;
                Runnable runnable = (Runnable) this.c;
                hp3 hp3Var = (hp3) this.d;
                ip3Var.getClass();
                runnable.run();
                Utilities.e.c(new ie3(ip3Var, hp3Var, (byte) 22));
                return;
            case 14:
                yq3 yq3Var = (yq3) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = yq3Var.H;
                arrayList9.clear();
                arrayList9.addAll(arrayList7);
                ArrayList arrayList10 = yq3Var.I;
                arrayList10.clear();
                arrayList10.addAll(arrayList8);
                return;
            case 15:
                zr3 zr3Var = (zr3) this.b;
                ((as3) this.c).i(zr3Var.a, zr3Var.b, (Exception) this.d);
                return;
            case 16:
                zr3 zr3Var2 = (zr3) this.b;
                ((as3) this.c).N(zr3Var2.a, zr3Var2.b, (ak2) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 18:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 19:
                ((fw3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (a77) this.d);
                return;
            case 20:
                zw3 zw3Var = (zw3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList11 = zw3Var.w;
                ax3 ax3Var = zw3Var.O;
                ArrayList arrayList12 = zw3Var.s;
                if (TextUtils.equals(str7, zw3Var.I)) {
                    zw3Var.y = 0;
                    arrayList12.clear();
                    arrayList11.clear();
                    zw3Var.E.clear();
                    zw3Var.n.clear();
                    zw3Var.y++;
                    arrayList12.add(null);
                    arrayList11.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList12.addAll(tL_messages_stickers.stickers);
                        zw3Var.y = tL_messages_stickers.stickers.size() + zw3Var.y;
                    }
                    zw3Var.J = zw3Var.I;
                    zw3Var.f();
                    pw3 pw3Var = ax3Var.b;
                    int i15 = pw3.q3;
                    pw3Var.C1(0, 0);
                    ax3Var.f.c(false);
                    ax3Var.e.n(false);
                    return;
                }
                return;
            case 21:
                vj0 vj0Var = (vj0) this.b;
                qoe qoeVar = (qoe) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    zo4 a3 = sme.a(vj0Var.a);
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
                    a3.a.b(new ux3(qoeVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    qoeVar.a(th6);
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
                id idVar = (id) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList13 = ExternalActionActivity.y;
                try {
                    idVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        id u0 = jj.u0(externalActionActivity, xd6.M0(2131743467, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new gf(externalActionActivity, tL_error, (byte) 9));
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
                    ed4.g(e7, true);
                    return;
                }
            case 24:
                uh7 uh7Var2 = (uh7) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                p8c p8cVar = (p8c) this.d;
                ArrayList arrayList15 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = uh7Var2.b;
                        ArrayList arrayList16 = new ArrayList();
                        int size5 = arrayList14.size();
                        int i16 = 0;
                        while (i16 < size5) {
                            Object obj5 = arrayList14.get(i16);
                            i16++;
                            arrayList16.add(Long.valueOf(((a94) obj5).b));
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
                                        if (TLdeserialize.hash == ((a94) arrayList14.get(i6)).b) {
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
                        ed4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    hl.d3(new hy3(p8cVar, arrayList15, (byte) 11));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 25:
                ic4 ic4Var = (ic4) this.b;
                int[] iArr = (int[]) this.c;
                zb4 zb4Var = (zb4) this.d;
                ic4Var.l = null;
                ic4Var.k = true;
                int i18 = iArr[0] - 1;
                iArr[0] = i18;
                if (i18 == 0) {
                    zb4Var.run();
                    return;
                }
                return;
            case 26:
                jc4 jc4Var = (jc4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (jc4Var.Y != 3 || jc4Var.z) {
                    fileArr[0] = jc4Var.J0;
                } else {
                    fileArr[0] = jc4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 27:
                zc4 zc4Var = (zc4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj6 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = je4.I;
                } else {
                    Integer num = (Integer) je4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        i5 = num.intValue();
                    }
                }
                zc4Var.Z(document, null, null, null, null, obj6, null, 0L, i5, zc4.N, 0L, false, 0);
                return;
            case 28:
                zc4 zc4Var2 = (zc4) this.b;
                bd4 bd4Var = (bd4) this.c;
                jc4 jc4Var2 = (jc4) this.d;
                if (((ArrayList) bd4Var.d).remove(jc4Var2)) {
                    zc4Var2.w.remove(jc4Var2.r);
                    bd4Var.b(jc4Var2.j);
                    return;
                }
                return;
            default:
                kd4 kd4Var = (kd4) this.b;
                File file = (File) this.c;
                jd4 jd4Var = (jd4) this.d;
                kd4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = kd4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, jd4Var.a);
                        sQLitePreparedStatement.bindInteger(3, jd4Var.b);
                        sQLitePreparedStatement.bindInteger(4, jd4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        ed4.g(e9, true);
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
