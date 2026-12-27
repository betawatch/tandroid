// default package

import android.content.Context;
import android.content.Intent;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p33(qi4 qi4Var, vq7 vq7Var, String str) {
        this.a = (byte) 23;
        this.b = qi4Var;
        this.d = vq7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05e8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        TLRPC.User user;
        SQLiteCursor sQLiteCursor2;
        int i;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        byte b = 4;
        byte b2 = 3;
        b2 = 3;
        int i2 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                yf1 yf1Var = (yf1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                n33 n33Var = (n33) yf1Var.f;
                n33Var.getClass();
                try {
                    ((mq4) n33Var.d.d).F(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = n33Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                xod xodVar = (xod) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                krd krdVar = (krd) this.d;
                xodVar.setText(charSequence);
                qsd.X(xodVar.getTextView(), ord.v6, krdVar);
                return;
            case 2:
                zp3 zp3Var = (zp3) this.b;
                fl1 fl1Var = (fl1) this.c;
                e eVar = (e) this.d;
                zp3Var.removeSelfFromStack();
                fl1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                zp3 zp3Var2 = (zp3) this.b;
                yp3 yp3Var = (yp3) this.c;
                int length = ((Object[]) this.d).length;
                zp3Var2.W4(yp3Var);
                np3 np3Var = zp3Var2.D0;
                if (np3Var == null || np3Var.getVisibility() != 0) {
                    return;
                }
                zp3Var2.D0.d();
                return;
            case 4:
                qp3 qp3Var = (qp3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qp7 qp7Var = (qp7) this.d;
                boolean z = zArr[0];
                zp3 zp3Var3 = qp3Var.b;
                if (z) {
                    zp3Var3.presentFragment(new wm4(qp7Var, null));
                    return;
                } else {
                    nn4.W0(zp3Var3, qp7Var, null);
                    return;
                }
            case 5:
                qq3 qq3Var = (qq3) this.b;
                at7 at7Var = (at7) this.c;
                pq3 pq3Var = (pq3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = at7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            arrayList4.add(Long.valueOf(queryFinalized.longValue(0)));
                            j = Math.max(j, queryFinalized.longValue(1));
                            str = queryFinalized.stringValue(2);
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor = queryFinalized;
                            try {
                                mk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                an.h3(new un7((Object) qq3Var, (Object) arrayList3, j, (Object) str, (Object) pq3Var, (byte) 6));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList l0 = at7Var.l0(arrayList4);
                    int size = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList4.get(i3);
                        i3++;
                        long longValue = ((Long) obj).longValue();
                        int size2 = l0.size();
                        int i4 = i2;
                        while (true) {
                            if (i2 < size2) {
                                Object obj2 = l0.get(i2);
                                i2++;
                                user = (TLRPC.User) obj2;
                                if (user != null) {
                                    arrayList = arrayList4;
                                    arrayList2 = l0;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    arrayList = arrayList4;
                                    arrayList2 = l0;
                                }
                                arrayList4 = arrayList;
                                l0 = arrayList2;
                            } else {
                                arrayList = arrayList4;
                                arrayList2 = l0;
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList3.add(user);
                        }
                        arrayList4 = arrayList;
                        i2 = i4;
                        l0 = arrayList2;
                    }
                    queryFinalized.dispose();
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                an.h3(new un7((Object) qq3Var, (Object) arrayList3, j, (Object) str, (Object) pq3Var, (byte) 6));
                return;
            case 6:
                yr3 yr3Var = (yr3) this.b;
                HashSet hashSet = (HashSet) this.c;
                nr3 nr3Var = (nr3) this.d;
                int i5 = yr3Var.w0;
                kq7 w1 = kq7.w1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    at7 b0 = at7.b0(i5);
                    try {
                        sQLiteDatabase = b0.b;
                    } catch (Exception e4) {
                        e = e4;
                        sQLiteCursor2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    if (booleanValue) {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT outbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        try {
                            try {
                            } catch (Exception e5) {
                                e = e5;
                                b0.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                i = 0;
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                            if (sQLiteCursor2.next()) {
                                i = sQLiteCursor2.intValue(0);
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                            i = 0;
                            sQLiteCursor2.dispose();
                            concurrentHashMap.put(l, Integer.valueOf(i));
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
                                i = intValue2;
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                        }
                        i = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i));
                    }
                }
                an.h3(nr3Var);
                return;
            case 7:
                ((wr3) this.b).a((fv6) this.d, (ArrayList) this.c);
                return;
            case 8:
                is3 is3Var = (is3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                gs3 gs3Var = (gs3) this.d;
                is3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                is3Var.b();
                gs3Var.d(null, null);
                return;
            case 9:
                nt3 nt3Var = (nt3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                nt3Var.getClass();
                DictationAsr.F0(str4, str5);
                nt3Var.D(str4);
                return;
            case 10:
                nt3 nt3Var2 = (nt3) this.b;
                String str6 = (String) this.c;
                hs3 hs3Var = (hs3) this.d;
                if (nt3Var2.r == 4) {
                    nt3Var2.J(3);
                    nt3Var2.y(str6);
                    nt3Var2.w.e(hs3Var.a(), false);
                    nt3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                lv3 lv3Var = (lv3) this.b;
                Runnable runnable = (Runnable) this.c;
                kv3 kv3Var = (kv3) this.d;
                lv3Var.getClass();
                runnable.run();
                Utilities.e.b(new uj3(lv3Var, kv3Var, (byte) 23));
                return;
            case 12:
                cx3 cx3Var = (cx3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = cx3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = cx3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 13:
                cy3 cy3Var = (cy3) this.b;
                ((dy3) this.c).a(cy3Var.a, cy3Var.b, (Exception) this.d);
                return;
            case 14:
                cy3 cy3Var2 = (cy3) this.b;
                ((dy3) this.c).m(cy3Var2.a, cy3Var2.b, (vqh) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((t24) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (vh7) this.d);
                return;
            case 18:
                m34 m34Var = (m34) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = m34Var.w;
                n34 n34Var = m34Var.R;
                ArrayList arrayList10 = m34Var.s;
                if (TextUtils.equals(str7, m34Var.L)) {
                    m34Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    m34Var.H.clear();
                    m34Var.n.clear();
                    m34Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof qnc) {
                        qnc qncVar = (qnc) tLObject;
                        arrayList10.addAll(qncVar.stickers);
                        m34Var.y = qncVar.stickers.size() + m34Var.y;
                    }
                    m34Var.M = m34Var.L;
                    m34Var.f();
                    c34 c34Var = n34Var.b;
                    int i6 = c34.r3;
                    c34Var.I1(0, 0);
                    n34Var.f.c(false);
                    n34Var.e.n(false);
                    return;
                }
                return;
            case 19:
                om0 om0Var = (om0) this.b;
                yrg yrgVar = (yrg) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    ow4 a = zpg.a(om0Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    nw4 nw4Var = (nw4) a.a;
                    synchronized (nw4Var.c) {
                        try {
                            nw4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new h44(yrgVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    yrgVar.a(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 20:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    firebaseMessagingService.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 21:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                df dfVar = (df) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    dfVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        df u0 = dl.u0(externalActionActivity, qo6.M0(2131743269, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new bh(externalActionActivity, tL_error, (byte) 9));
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
                } catch (Exception e6) {
                    mk4.g(e6, true);
                    return;
                }
            case 22:
                at7 at7Var2 = (at7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                b9e b9eVar = (b9e) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = at7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((xf4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                c3c a2 = c3c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (a2 != null) {
                                    int i8 = -1;
                                    while (i2 < arrayList12.size()) {
                                        if (a2.hash == ((xf4) arrayList12.get(i2)).b) {
                                            i8 = i2;
                                        }
                                        i2++;
                                    }
                                    if (i8 >= 0 && i8 < arrayList13.size()) {
                                        arrayList13.set(i8, a2);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e7) {
                        mk4.g(e7, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    an.h3(new e34(b9eVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                qi4 qi4Var = (qi4) this.b;
                vq7 vq7Var = (vq7) this.d;
                String str8 = (String) this.c;
                ni4.g.put(Long.valueOf(qi4Var.c), vq7Var);
                ni4.h(str8).b(qi4Var);
                return;
            case 24:
                qj4 qj4Var = (qj4) this.b;
                int[] iArr = (int[]) this.c;
                hj4 hj4Var = (hj4) this.d;
                qj4Var.l = null;
                qj4Var.k = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    hj4Var.run();
                    return;
                }
                return;
            case 25:
                rj4 rj4Var = (rj4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (rj4Var.Z != 3 || rj4Var.A) {
                    fileArr[0] = rj4Var.K0;
                } else {
                    fileArr[0] = rj4Var.M0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                hk4 hk4Var = (hk4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = ul4.L;
                } else {
                    Integer num = (Integer) ul4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                hk4Var.b0(document, null, null, null, null, obj4, null, 0L, b2, hk4.Q, 0L, false, 0);
                return;
            case 27:
                hk4 hk4Var2 = (hk4) this.b;
                jk4 jk4Var = (jk4) this.c;
                rj4 rj4Var2 = (rj4) this.d;
                if (((ArrayList) jk4Var.d).remove(rj4Var2)) {
                    hk4Var2.w.remove(rj4Var2.s);
                    jk4Var.b(rj4Var2.j);
                    return;
                }
                return;
            case 28:
                uk4 uk4Var = (uk4) this.b;
                File file = (File) this.c;
                tk4 tk4Var = (tk4) this.d;
                uk4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = uk4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, tk4Var.a);
                        sQLitePreparedStatement.bindInteger(3, tk4Var.b);
                        sQLitePreparedStatement.bindInteger(4, tk4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e8) {
                        mk4.g(e8, true);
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
                zn4 zn4Var = (zn4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                zn4Var.getClass();
                zn4.F0(tL_error2, zn4Var, x51.b0(zn4Var));
                if (tLObject2 instanceof wic) {
                    kq7.g1().edit().putBoolean("n_0", true).apply();
                    zn4Var.getMessagesController().p3(true, null);
                    wic wicVar = (wic) tLObject2;
                    wm4 wm4Var = new wm4(zn4Var.r, wicVar.invite);
                    wm4Var.y = new an4(zn4Var, b2);
                    wm4Var.x = new an4(zn4Var, b);
                    zn4Var.presentFragment(wm4Var);
                    an.i3(new en4(zn4Var, wicVar, b), 200L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ p33(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
