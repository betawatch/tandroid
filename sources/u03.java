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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u03(xe4 xe4Var, yj7 yj7Var, String str) {
        this.a = (byte) 23;
        this.b = xe4Var;
        this.d = yj7Var;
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
        qzc qzcVar;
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
                pe1 pe1Var = (pe1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                s03 s03Var = (s03) pe1Var.f;
                s03Var.getClass();
                try {
                    ((sm4) s03Var.d.d).N(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = s03Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                jge jgeVar = (jge) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                wie wieVar = (wie) this.d;
                jgeVar.setText(charSequence);
                cke.X(jgeVar.getTextView(), aje.v6, wieVar);
                return;
            case 2:
                zm3 zm3Var = (zm3) this.b;
                uj1 uj1Var = (uj1) this.c;
                e eVar = (e) this.d;
                zm3Var.removeSelfFromStack();
                uj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                zm3 zm3Var2 = (zm3) this.b;
                ym3 ym3Var = (ym3) this.c;
                int length = ((Object[]) this.d).length;
                zm3Var2.W4(ym3Var);
                nm3 nm3Var = zm3Var2.D0;
                if (nm3Var == null || nm3Var.getVisibility() != 0) {
                    return;
                }
                zm3Var2.D0.d();
                return;
            case 4:
                qm3 qm3Var = (qm3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ni7 ni7Var = (ni7) this.d;
                boolean z = zArr[0];
                zm3 zm3Var3 = qm3Var.b;
                if (z) {
                    zm3Var3.presentFragment(new ej4(ni7Var, null));
                    return;
                } else {
                    vj4.W0(zm3Var3, ni7Var, null);
                    return;
                }
            case 5:
                qn3 qn3Var = (qn3) this.b;
                xl7 xl7Var = (xl7) this.c;
                pn3 pn3Var = (pn3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = xl7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                tg4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nm.h3(new mg7((Object) qn3Var, (Object) arrayList3, j, (Object) str, (Object) pn3Var, (byte) 6));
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
                    ArrayList l0 = xl7Var.l0(arrayList4);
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
                                qzcVar = (qzc) obj2;
                                if (qzcVar != null) {
                                    arrayList = arrayList4;
                                    arrayList2 = l0;
                                    if (qzcVar.id == longValue) {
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
                                qzcVar = null;
                            }
                        }
                        if (qzcVar != null) {
                            arrayList3.add(qzcVar);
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
                nm.h3(new mg7((Object) qn3Var, (Object) arrayList3, j, (Object) str, (Object) pn3Var, (byte) 6));
                return;
            case 6:
                xo3 xo3Var = (xo3) this.b;
                HashSet hashSet = (HashSet) this.c;
                no3 no3Var = (no3) this.d;
                int i5 = xo3Var.w0;
                gj7 w1 = gj7.w1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    xl7 b0 = xl7.b0(i5);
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
                nm.h3(no3Var);
                return;
            case 7:
                ((vo3) this.b).a((xo6) this.d, (ArrayList) this.c);
                return;
            case 8:
                hp3 hp3Var = (hp3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                fp3 fp3Var = (fp3) this.d;
                hp3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                hp3Var.b();
                fp3Var.d(null, null);
                return;
            case 9:
                mq3 mq3Var = (mq3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                mq3Var.getClass();
                DictationAsr.F0(str4, str5);
                mq3Var.B(str4);
                return;
            case 10:
                mq3 mq3Var2 = (mq3) this.b;
                String str6 = (String) this.c;
                gp3 gp3Var = (gp3) this.d;
                if (mq3Var2.r == 4) {
                    mq3Var2.H(3);
                    mq3Var2.w(str6);
                    mq3Var2.w.e(gp3Var.a(), false);
                    mq3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                ks3 ks3Var = (ks3) this.b;
                Runnable runnable = (Runnable) this.c;
                js3 js3Var = (js3) this.d;
                ks3Var.getClass();
                runnable.run();
                Utilities.e.b(new zg3(ks3Var, js3Var, (byte) 23));
                return;
            case 12:
                au3 au3Var = (au3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = au3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = au3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 13:
                bv3 bv3Var = (bv3) this.b;
                ((cv3) this.c).a(bv3Var.a, bv3Var.b, (Exception) this.d);
                return;
            case 14:
                bv3 bv3Var2 = (bv3) this.b;
                ((cv3) this.c).x(bv3Var2.a, bv3Var2.b, (gn7) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((rz3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (xa7) this.d);
                return;
            case 18:
                j04 j04Var = (j04) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = j04Var.w;
                k04 k04Var = j04Var.R;
                ArrayList arrayList10 = j04Var.s;
                if (TextUtils.equals(str7, j04Var.L)) {
                    j04Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    j04Var.H.clear();
                    j04Var.n.clear();
                    j04Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof eed) {
                        eed eedVar = (eed) tLObject;
                        arrayList10.addAll(eedVar.stickers);
                        j04Var.y = eedVar.stickers.size() + j04Var.y;
                    }
                    j04Var.M = j04Var.L;
                    j04Var.f();
                    a04 a04Var = k04Var.b;
                    int i6 = a04.r3;
                    a04Var.I1(0, 0);
                    k04Var.f.c(false);
                    k04Var.e.n(false);
                    return;
                }
                return;
            case 19:
                s43 s43Var = (s43) this.b;
                xih xihVar = (xih) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    ps4 a = wgh.a(s43Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    os4 os4Var = (os4) a.a;
                    synchronized (os4Var.c) {
                        try {
                            os4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new e14(xihVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    xihVar.a(th6);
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
                ze zeVar = (ze) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    zeVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ze u0 = qk.u0(externalActionActivity, ki6.M0(2131743269, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new yg(externalActionActivity, tL_error, (byte) 9));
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
                    tg4.g(e6, true);
                    return;
                }
            case 22:
                xl7 xl7Var2 = (xl7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                yze yzeVar = (yze) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = xl7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((hc4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                g0c a2 = g0c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (a2 != null) {
                                    int i8 = -1;
                                    while (i2 < arrayList12.size()) {
                                        if (a2.hash == ((hc4) arrayList12.get(i2)).b) {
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
                        tg4.g(e7, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    nm.h3(new b04(yzeVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                xe4 xe4Var = (xe4) this.b;
                yj7 yj7Var = (yj7) this.d;
                String str8 = (String) this.c;
                ue4.g.put(Long.valueOf(xe4Var.c), yj7Var);
                ue4.h(str8).b(xe4Var);
                return;
            case 24:
                yf4 yf4Var = (yf4) this.b;
                int[] iArr = (int[]) this.c;
                pf4 pf4Var = (pf4) this.d;
                yf4Var.m = null;
                yf4Var.l = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    pf4Var.run();
                    return;
                }
                return;
            case 25:
                zf4 zf4Var = (zf4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (zf4Var.X != 3 || zf4Var.z) {
                    fileArr[0] = zf4Var.G0;
                } else {
                    fileArr[0] = zf4Var.I0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                og4 og4Var = (og4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = bi4.L;
                } else {
                    Integer num = (Integer) bi4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                og4Var.b0(document, null, null, null, null, obj4, null, 0L, b2, og4.Q, 0L, false, 0);
                return;
            case 27:
                og4 og4Var2 = (og4) this.b;
                qg4 qg4Var = (qg4) this.c;
                zf4 zf4Var2 = (zf4) this.d;
                if (((ArrayList) qg4Var.d).remove(zf4Var2)) {
                    og4Var2.w.remove(zf4Var2.r);
                    qg4Var.b(zf4Var2.j);
                    return;
                }
                return;
            case 28:
                bh4 bh4Var = (bh4) this.b;
                File file = (File) this.c;
                ah4 ah4Var = (ah4) this.d;
                bh4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = bh4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, ah4Var.a);
                        sQLitePreparedStatement.bindInteger(3, ah4Var.b);
                        sQLitePreparedStatement.bindInteger(4, ah4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e8) {
                        tg4.g(e8, true);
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
                hk4 hk4Var = (hk4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                hk4Var.getClass();
                hk4.F0(tL_error2, hk4Var, u41.b0(hk4Var));
                if (tLObject2 instanceof x6d) {
                    gj7.g1().edit().putBoolean("n_0", true).apply();
                    hk4Var.getMessagesController().p3(true, null);
                    x6d x6dVar = (x6d) tLObject2;
                    ej4 ej4Var = new ej4(hk4Var.r, x6dVar.invite);
                    ej4Var.y = new ij4(hk4Var, b2);
                    ej4Var.x = new ij4(hk4Var, b);
                    hk4Var.presentFragment(ej4Var);
                    nm.i3(new mj4(hk4Var, x6dVar, b), 200L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ u03(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
