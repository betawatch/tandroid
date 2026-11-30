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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class lv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lv2(Object obj, Object obj2, Object obj3, byte b) {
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
        rv2 rv2Var;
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
                uv2 uv2Var = (uv2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                boolean z2 = false;
                for (int i7 = 0; i7 < updates.users.size(); i7++) {
                    TLRPC.User user3 = updates.users.get(i7);
                    if (user3.contact && (rv2Var = (rv2) uv2Var.a0.get(user3.phone)) != null) {
                        String a = rv2.a(rv2Var.i, rv2Var.j);
                        String a2 = rv2.a(user2.first_name, user2.last_name);
                        if (rv2Var.m == null) {
                            rv2Var.m = user2;
                            if (!a.equals(a2)) {
                                ArrayList arrayList = (ArrayList) uv2Var.c0.get(a2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    uv2Var.c0.put(a2, arrayList);
                                    uv2Var.d0.add(a2);
                                }
                                arrayList.add(rv2Var);
                                ArrayList arrayList2 = (ArrayList) uv2Var.c0.get(a);
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < size) {
                                            Object obj = arrayList2.get(i8);
                                            i8++;
                                            if (obj instanceof rv2) {
                                                rv2 rv2Var2 = (rv2) obj;
                                                if (rv2Var2.a == rv2Var.a) {
                                                    if (arrayList2.remove(rv2Var2) && arrayList2.isEmpty()) {
                                                        uv2Var.c0.remove(a);
                                                        uv2Var.d0.remove(a);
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
                    if (user3.contact && uv2Var.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = user3.id;
                        uv2Var.f0.add(tL_contact);
                        uv2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                uv2Var.d(true);
                if (z2) {
                    i = 0;
                    uv2Var.E(uv2Var.c0, uv2Var.d0, uv2Var.e0, false);
                } else {
                    i = 0;
                }
                uv2Var.getNotificationCenter().k(25, new Object[i]);
                return;
            case 1:
                uv2 uv2Var2 = (uv2) this.b;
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
                            TLRPC.User X1 = uv2Var2.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList3.add(tL_user);
                        }
                    }
                    i2 = 1;
                    uv2Var2.getMessagesStorage().m2(arrayList3, true);
                }
                ep7 notificationCenter = uv2Var2.getNotificationCenter();
                int i10 = ce7.s5;
                Object[] objArr = new Object[i2];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 2:
                bd1 bd1Var = (bd1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                hz2 hz2Var = (hz2) bd1Var.f;
                hz2Var.getClass();
                try {
                    ((si4) hz2Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = hz2Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 3:
                xnb xnbVar = (xnb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                kqb kqbVar = (kqb) this.d;
                xnbVar.setText(charSequence);
                nrb.X(xnbVar.getTextView(), pqb.B6, kqbVar);
                return;
            case 4:
                dk3 dk3Var = (dk3) this.b;
                ii1 ii1Var = (ii1) this.c;
                e eVar = (e) this.d;
                dk3Var.removeSelfFromStack();
                ii1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 5:
                dk3 dk3Var2 = (dk3) this.b;
                ck3 ck3Var = (ck3) this.c;
                int length = ((Object[]) this.d).length;
                dk3Var2.N4(ck3Var);
                rj3 rj3Var = dk3Var2.A0;
                if (rj3Var == null || rj3Var.getVisibility() != 0) {
                    return;
                }
                dk3Var2.A0.d();
                return;
            case 6:
                uj3 uj3Var = (uj3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                id7 id7Var = (id7) this.d;
                boolean z3 = zArr[0];
                dk3 dk3Var3 = uj3Var.b;
                if (z3) {
                    dk3Var3.presentFragment(new gf4(id7Var, null));
                    return;
                } else {
                    xf4.b1(dk3Var3, id7Var, null);
                    return;
                }
            case 7:
                vk3 vk3Var = (vk3) this.b;
                rg7 rg7Var = (rg7) this.c;
                uk3 uk3Var = (uk3) this.d;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = rg7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        yc4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        gl.d3(new lb7((Object) vk3Var, (Object) arrayList5, j, (Object) str, (Object) uk3Var, (byte) 6));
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
                    ArrayList k0 = rg7Var.k0(arrayList6);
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
                gl.d3(new lb7((Object) vk3Var, (Object) arrayList5, j, (Object) str, (Object) uk3Var, (byte) 6));
                return;
            case 8:
                dm3 dm3Var = (dm3) this.b;
                HashSet hashSet = (HashSet) this.c;
                tl3 tl3Var = (tl3) this.d;
                int i14 = dm3Var.t0;
                ce7 s1 = ce7.s1(i14);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.Q : s1.P;
                    rg7 a0 = rg7.a0(i14);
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
                gl.d3(tl3Var);
                return;
            case 9:
                ((bm3) this.b).a((ej6) this.d, (ArrayList) this.c);
                return;
            case 10:
                nm3 nm3Var = (nm3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                lm3 lm3Var = (lm3) this.d;
                nm3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                nm3Var.b();
                lm3Var.c(null, null);
                return;
            case 11:
                ln3 ln3Var = (ln3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                ln3Var.getClass();
                DictationAsr.d0(str4, str5);
                ln3Var.D(str4);
                return;
            case 12:
                ln3 ln3Var2 = (ln3) this.b;
                String str6 = (String) this.c;
                mm3 mm3Var = (mm3) this.d;
                if (ln3Var2.r == 4) {
                    ln3Var2.J(3);
                    ln3Var2.y(str6);
                    ln3Var2.w.e(mm3Var.a(), false);
                    ln3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 13:
                fp3 fp3Var = (fp3) this.b;
                Runnable runnable = (Runnable) this.c;
                ep3 ep3Var = (ep3) this.d;
                fp3Var.getClass();
                runnable.run();
                Utilities.e.c(new fe3(fp3Var, ep3Var, (byte) 22));
                return;
            case 14:
                vq3 vq3Var = (vq3) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = vq3Var.H;
                arrayList9.clear();
                arrayList9.addAll(arrayList7);
                ArrayList arrayList10 = vq3Var.I;
                arrayList10.clear();
                arrayList10.addAll(arrayList8);
                return;
            case 15:
                wr3 wr3Var = (wr3) this.b;
                ((xr3) this.c).i(wr3Var.a, wr3Var.b, (Exception) this.d);
                return;
            case 16:
                wr3 wr3Var2 = (wr3) this.b;
                ((xr3) this.c).N(wr3Var2.a, wr3Var2.b, (zj2) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 18:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 19:
                ((cw3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (y57) this.d);
                return;
            case 20:
                ww3 ww3Var = (ww3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList11 = ww3Var.w;
                xw3 xw3Var = ww3Var.O;
                ArrayList arrayList12 = ww3Var.s;
                if (TextUtils.equals(str7, ww3Var.I)) {
                    ww3Var.y = 0;
                    arrayList12.clear();
                    arrayList11.clear();
                    ww3Var.E.clear();
                    ww3Var.n.clear();
                    ww3Var.y++;
                    arrayList12.add(null);
                    arrayList11.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList12.addAll(tL_messages_stickers.stickers);
                        ww3Var.y = tL_messages_stickers.stickers.size() + ww3Var.y;
                    }
                    ww3Var.J = ww3Var.I;
                    ww3Var.f();
                    mw3 mw3Var = xw3Var.b;
                    int i15 = mw3.q3;
                    mw3Var.C1(0, 0);
                    xw3Var.f.c(false);
                    xw3Var.e.n(false);
                    return;
                }
                return;
            case 21:
                vj0 vj0Var = (vj0) this.b;
                ome omeVar = (ome) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    uo4 a3 = wke.a(vj0Var.a);
                    if (a3 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    to4 to4Var = (to4) a3.a;
                    synchronized (to4Var.c) {
                        try {
                            to4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a3.a.b(new rx3(omeVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    omeVar.a(th6);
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
                hd hdVar = (hd) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList13 = ExternalActionActivity.y;
                try {
                    hdVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        hd u0 = ij.u0(externalActionActivity, sc6.M0(2131743467, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new ff(externalActionActivity, tL_error, (byte) 9));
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
                    yc4.g(e7, true);
                    return;
                }
            case 24:
                rg7 rg7Var2 = (rg7) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                i7c i7cVar = (i7c) this.d;
                ArrayList arrayList15 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = rg7Var2.b;
                        ArrayList arrayList16 = new ArrayList();
                        int size5 = arrayList14.size();
                        int i16 = 0;
                        while (i16 < size5) {
                            Object obj5 = arrayList14.get(i16);
                            i16++;
                            arrayList16.add(Long.valueOf(((y84) obj5).b));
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
                                        if (TLdeserialize.hash == ((y84) arrayList14.get(i6)).b) {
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
                        yc4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    gl.d3(new ey3(i7cVar, arrayList15, (byte) 11));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 25:
                cc4 cc4Var = (cc4) this.b;
                int[] iArr = (int[]) this.c;
                tb4 tb4Var = (tb4) this.d;
                cc4Var.l = null;
                cc4Var.k = true;
                int i18 = iArr[0] - 1;
                iArr[0] = i18;
                if (i18 == 0) {
                    tb4Var.run();
                    return;
                }
                return;
            case 26:
                dc4 dc4Var = (dc4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (dc4Var.Y != 3 || dc4Var.z) {
                    fileArr[0] = dc4Var.J0;
                } else {
                    fileArr[0] = dc4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 27:
                tc4 tc4Var = (tc4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj6 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = de4.I;
                } else {
                    Integer num = (Integer) de4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        i5 = num.intValue();
                    }
                }
                tc4Var.Z(document, null, null, null, null, obj6, null, 0L, i5, tc4.N, 0L, false, 0);
                return;
            case 28:
                tc4 tc4Var2 = (tc4) this.b;
                vc4 vc4Var = (vc4) this.c;
                dc4 dc4Var2 = (dc4) this.d;
                if (((ArrayList) vc4Var.d).remove(dc4Var2)) {
                    tc4Var2.w.remove(dc4Var2.r);
                    vc4Var.b(dc4Var2.j);
                    return;
                }
                return;
            default:
                ed4 ed4Var = (ed4) this.b;
                File file = (File) this.c;
                dd4 dd4Var = (dd4) this.d;
                ed4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = ed4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, dd4Var.a);
                        sQLitePreparedStatement.bindInteger(3, dd4Var.b);
                        sQLitePreparedStatement.bindInteger(4, dd4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        yc4.g(e9, true);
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
