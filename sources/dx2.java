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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dx2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05c8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLiteCursor sQLiteCursor;
        boolean z;
        String str;
        int i2;
        TLRPC.User user;
        SQLiteCursor sQLiteCursor2;
        int i3;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        byte b = 4;
        byte b2 = 3;
        b2 = 3;
        int i4 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r8 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                ix2 ix2Var = (ix2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (vector.objects.isEmpty()) {
                    i = 1;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<T> arrayList2 = vector.objects;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        TLRPC.TL_user tL_user = new TLRPC.TL_user();
                        TLRPC.TL_contactStatus tL_contactStatus = (TLRPC.TL_contactStatus) obj;
                        if (tL_contactStatus != null) {
                            TLRPC.UserStatus userStatus = tL_contactStatus.status;
                            if (userStatus instanceof TLRPC.TL_userStatusRecently) {
                                userStatus.expires = userStatus.by_me ? -1000 : -100;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastWeek) {
                                userStatus.expires = userStatus.by_me ? -1001 : -101;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastMonth) {
                                userStatus.expires = userStatus.by_me ? -1002 : -102;
                            }
                            TLRPC.User X1 = ix2Var.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList.add(tL_user);
                        }
                    }
                    i = 1;
                    ix2Var.getMessagesStorage().m2(arrayList, true);
                }
                ds7 notificationCenter = ix2Var.getNotificationCenter();
                int i6 = yg7.s5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                zd1 zd1Var = (zd1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                u03 u03Var = (u03) zd1Var.f;
                u03Var.getClass();
                try {
                    ((pk4) u03Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = u03Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                frb frbVar = (frb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                rtb rtbVar = (rtb) this.d;
                frbVar.setText(charSequence);
                uub.X(frbVar.getTextView(), wtb.B6, rtbVar);
                return;
            case 3:
                rl3 rl3Var = (rl3) this.b;
                hj1 hj1Var = (hj1) this.c;
                e eVar = (e) this.d;
                rl3Var.removeSelfFromStack();
                hj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                rl3 rl3Var2 = (rl3) this.b;
                ql3 ql3Var = (ql3) this.c;
                int length = ((Object[]) this.d).length;
                rl3Var2.O4(ql3Var);
                fl3 fl3Var = rl3Var2.A0;
                if (fl3Var == null || fl3Var.getVisibility() != 0) {
                    return;
                }
                rl3Var2.A0.d();
                return;
            case 5:
                il3 il3Var = (il3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                eg7 eg7Var = (eg7) this.d;
                boolean z2 = zArr[0];
                rl3 rl3Var3 = il3Var.b;
                if (z2) {
                    rl3Var3.presentFragment(new ch4(eg7Var, null));
                    return;
                } else {
                    sh4.V0(rl3Var3, eg7Var, null);
                    return;
                }
            case 6:
                im3 im3Var = (im3) this.b;
                oj7 oj7Var = (oj7) this.c;
                hm3 hm3Var = (hm3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = oj7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    arrayList4.add(Long.valueOf(queryFinalized.longValue(0)));
                                    j = Math.max(j, queryFinalized.longValue(1));
                                    str = queryFinalized.stringValue(2);
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        ue4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        ol.d3(new ge7((Object) im3Var, (Object) arrayList3, j, (Object) str, (Object) hm3Var, (byte) 6));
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
                    ArrayList k0 = oj7Var.k0(arrayList4);
                    int size2 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList4.get(i7);
                        int i8 = i7 + 1;
                        long longValue = ((Long) obj2).longValue();
                        int size3 = k0.size();
                        int i9 = i4;
                        while (true) {
                            if (i4 < size3) {
                                Object obj3 = k0.get(i4);
                                i4++;
                                user = (TLRPC.User) obj3;
                                if (user != null) {
                                    i2 = i8;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    i2 = i8;
                                }
                                i8 = i2;
                            } else {
                                i2 = i8;
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList3.add(user);
                        }
                        i7 = i2;
                        i4 = i9;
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
                ol.d3(new ge7((Object) im3Var, (Object) arrayList3, j, (Object) str, (Object) hm3Var, (byte) 6));
                return;
            case 7:
                qn3 qn3Var = (qn3) this.b;
                HashSet hashSet = (HashSet) this.c;
                gn3 gn3Var = (gn3) this.d;
                int i10 = qn3Var.t0;
                yg7 s1 = yg7.s1(i10);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.Q : s1.P;
                    oj7 a0 = oj7.a0(i10);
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
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteCursor3 = sQLiteCursor2;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            a0.p(e, true);
                            if (sQLiteCursor2 != null) {
                                sQLiteCursor2.dispose();
                            }
                            i3 = 0;
                            concurrentHashMap.put(l, Integer.valueOf(i3));
                        }
                        if (sQLiteCursor2.next()) {
                            i3 = sQLiteCursor2.intValue(0);
                            sQLiteCursor2.dispose();
                            concurrentHashMap.put(l, Integer.valueOf(i3));
                        }
                        i3 = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i3));
                    } else {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT last_mid, inbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        if (sQLiteCursor2.next()) {
                            int intValue = sQLiteCursor2.intValue(0);
                            int intValue2 = sQLiteCursor2.intValue(1);
                            if (intValue2 <= intValue) {
                                i3 = intValue2;
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i3));
                            }
                        }
                        i3 = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i3));
                    }
                }
                ol.d3(gn3Var);
                return;
            case 8:
                ((on3) this.b).a((zl6) this.d, (ArrayList) this.c);
                return;
            case 9:
                ao3 ao3Var = (ao3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                yn3 yn3Var = (yn3) this.d;
                ao3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                ao3Var.b();
                yn3Var.c(null, null);
                return;
            case 10:
                cp3 cp3Var = (cp3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                cp3Var.getClass();
                DictationAsr.k0(str4, str5);
                cp3Var.D(str4);
                return;
            case 11:
                cp3 cp3Var2 = (cp3) this.b;
                String str6 = (String) this.c;
                zn3 zn3Var = (zn3) this.d;
                if (cp3Var2.r == 4) {
                    cp3Var2.J(3);
                    cp3Var2.y(str6);
                    cp3Var2.w.e(zn3Var.a(), false);
                    cp3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                wq3 wq3Var = (wq3) this.b;
                Runnable runnable = (Runnable) this.c;
                vq3 vq3Var = (vq3) this.d;
                wq3Var.getClass();
                runnable.run();
                Utilities.e.c(new ui3(wq3Var, vq3Var, (byte) 21));
                return;
            case 13:
                ms3 ms3Var = (ms3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = ms3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = ms3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                nt3 nt3Var = (nt3) this.b;
                ((ot3) this.c).h(nt3Var.a, nt3Var.b, (Exception) this.d);
                return;
            case 15:
                nt3 nt3Var2 = (nt3) this.b;
                ((ot3) this.c).N(nt3Var2.a, nt3Var2.b, (gl2) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((wx3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (s87) this.d);
                return;
            case 19:
                qy3 qy3Var = (qy3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = qy3Var.w;
                ry3 ry3Var = qy3Var.O;
                ArrayList arrayList10 = qy3Var.s;
                if (TextUtils.equals(str7, qy3Var.I)) {
                    qy3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    qy3Var.E.clear();
                    qy3Var.n.clear();
                    qy3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        qy3Var.y = tL_messages_stickers.stickers.size() + qy3Var.y;
                    }
                    qy3Var.J = qy3Var.I;
                    qy3Var.f();
                    hy3 hy3Var = ry3Var.b;
                    int i11 = hy3.q3;
                    hy3Var.G1(0, 0);
                    ry3Var.f.c(false);
                    ry3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                f43 f43Var = (f43) this.b;
                vqe vqeVar = (vqe) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    oq4 a = uoe.a(f43Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    nq4 nq4Var = (nq4) a.a;
                    synchronized (nq4Var.c) {
                        try {
                            nq4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new lz3(vqeVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    vqeVar.a(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 21:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    firebaseMessagingService.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 22:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                pd pdVar = (pd) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    pdVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        pd u0 = qj.u0(externalActionActivity, of6.M0(2131743461, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new of(externalActionActivity, tL_error, (byte) 9));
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
                    ue4.g(e7, true);
                    return;
                }
            case 23:
                oj7 oj7Var2 = (oj7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                pac pacVar = (pac) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = oj7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj4 = arrayList12.get(i12);
                            i12++;
                            arrayList14.add(Long.valueOf(((pa4) obj4).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i13 = -1;
                                    while (i4 < arrayList12.size()) {
                                        if (TLdeserialize.hash == ((pa4) arrayList12.get(i4)).b) {
                                            i13 = i4;
                                        }
                                        i4++;
                                    }
                                    if (i13 >= 0 && i13 < arrayList13.size()) {
                                        arrayList13.set(i13, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e8) {
                        ue4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    ol.d3(new c24(pacVar, arrayList13, (byte) 10));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                yd4 yd4Var = (yd4) this.b;
                int[] iArr = (int[]) this.c;
                pd4 pd4Var = (pd4) this.d;
                yd4Var.l = null;
                yd4Var.k = true;
                int i14 = iArr[0] - 1;
                iArr[0] = i14;
                if (i14 == 0) {
                    pd4Var.run();
                    return;
                }
                return;
            case 25:
                zd4 zd4Var = (zd4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (zd4Var.Y != 3 || zd4Var.z) {
                    fileArr[0] = zd4Var.J0;
                } else {
                    fileArr[0] = zd4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                pe4 pe4Var = (pe4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = zf4.I;
                } else {
                    Integer num = (Integer) zf4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                pe4Var.a0(document, null, null, null, null, obj5, null, 0L, b2, pe4.N, 0L, false, 0);
                return;
            case 27:
                pe4 pe4Var2 = (pe4) this.b;
                re4 re4Var = (re4) this.c;
                zd4 zd4Var2 = (zd4) this.d;
                if (((ArrayList) re4Var.d).remove(zd4Var2)) {
                    pe4Var2.w.remove(zd4Var2.r);
                    re4Var.b(zd4Var2.j);
                    return;
                }
                return;
            case 28:
                af4 af4Var = (af4) this.b;
                File file = (File) this.c;
                ze4 ze4Var = (ze4) this.d;
                af4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = af4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, ze4Var.a);
                        sQLitePreparedStatement.bindInteger(3, ze4Var.b);
                        sQLitePreparedStatement.bindInteger(4, ze4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        ue4.g(e9, true);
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
            default:
                gi4 gi4Var = (gi4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                gi4Var.getClass();
                gi4.x0(tL_error2, gi4Var, b41.b0(gi4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    yg7.e1().edit().putBoolean("n_0", true).apply();
                    gi4Var.getMessagesController().j3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    ch4 ch4Var = new ch4(gi4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    ch4Var.y = new gh4(gi4Var, b2);
                    ch4Var.x = new gh4(gi4Var, b);
                    gi4Var.presentFragment(ch4Var);
                    ol.e3(new c24(gi4Var, tL_chatlists_exportedChatlistInvite, (byte) 29), 200L);
                    return;
                }
                return;
        }
    }
}
