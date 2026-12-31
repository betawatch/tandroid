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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ov2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ov2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0587  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLiteCursor sQLiteCursor;
        boolean z;
        String str;
        s8d s8dVar;
        int i2;
        SQLiteCursor sQLiteCursor2;
        int i3;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        int i4 = 3;
        SQLiteCursor sQLiteCursor3 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r7 = null;
        SQLiteCursor sQLiteCursor4 = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                uv2 uv2Var = (uv2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (vector.objects.isEmpty()) {
                    i = 1;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<T> arrayList2 = vector.objects;
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ead eadVar = new ead();
                        lub lubVar = (lub) obj;
                        if (lubVar != null) {
                            t9d t9dVar = lubVar.status;
                            if (t9dVar instanceof bad) {
                                t9dVar.expires = t9dVar.by_me ? -1000 : -100;
                            } else if (t9dVar instanceof x9d) {
                                t9dVar.expires = t9dVar.by_me ? -1001 : -101;
                            } else if (t9dVar instanceof v9d) {
                                t9dVar.expires = t9dVar.by_me ? -1002 : -102;
                            }
                            s8d b2 = uv2Var.getMessagesController().b2(Long.valueOf(lubVar.user_id));
                            if (b2 != null) {
                                b2.status = lubVar.status;
                            }
                            eadVar.status = lubVar.status;
                            arrayList.add(eadVar);
                        }
                    }
                    i = 1;
                    uv2Var.getMessagesStorage().s2(arrayList, true);
                }
                ws7 notificationCenter = uv2Var.getNotificationCenter();
                int i7 = gg7.A5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                be1 be1Var = (be1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                fz2 fz2Var = (fz2) be1Var.f;
                fz2Var.getClass();
                try {
                    ((gk4) fz2Var.d.d).V(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = fz2Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                hse hseVar = (hse) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                wue wueVar = (wue) this.d;
                hseVar.setText(charSequence);
                bwe.X(hseVar.getTextView(), ave.v6, wueVar);
                return;
            case 3:
                jl3 jl3Var = (jl3) this.b;
                ej1 ej1Var = (ej1) this.c;
                e eVar = (e) this.d;
                jl3Var.removeSelfFromStack();
                ej1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                jl3 jl3Var2 = (jl3) this.b;
                il3 il3Var = (il3) this.c;
                int length = ((Object[]) this.d).length;
                jl3Var2.W4(il3Var);
                yk3 yk3Var = jl3Var2.D0;
                if (yk3Var == null || yk3Var.getVisibility() != 0) {
                    return;
                }
                jl3Var2.D0.d();
                return;
            case 5:
                uh2 uh2Var = (uh2) this.b;
                boolean[] zArr = (boolean[]) this.c;
                mf7 mf7Var = (mf7) this.d;
                boolean z2 = zArr[0];
                jl3 jl3Var3 = (jl3) uh2Var.c;
                if (z2) {
                    jl3Var3.presentFragment(new zg4(mf7Var, null));
                    return;
                } else {
                    ph4.W0(jl3Var3, mf7Var, null);
                    return;
                }
            case 6:
                am3 am3Var = (am3) this.b;
                wi7 wi7Var = (wi7) this.c;
                zl3 zl3Var = (zl3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = wi7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        qe4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        pm.h3(new fd7((Object) am3Var, (Object) arrayList3, j, (Object) str, (Object) zl3Var, (byte) 6));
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
                    ArrayList m0 = wi7Var.m0(arrayList4);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj2 = arrayList4.get(i8);
                        i8++;
                        long longValue = ((Long) obj2).longValue();
                        int size3 = m0.size();
                        int i9 = i5;
                        while (true) {
                            if (i5 < size3) {
                                Object obj3 = m0.get(i5);
                                int i10 = i5 + 1;
                                s8dVar = (s8d) obj3;
                                if (s8dVar != null) {
                                    i2 = i10;
                                    if (s8dVar.id == longValue) {
                                    }
                                } else {
                                    i2 = i10;
                                }
                                i5 = i2;
                            } else {
                                s8dVar = null;
                            }
                        }
                        if (s8dVar != null) {
                            arrayList3.add(s8dVar);
                        }
                        i5 = i9;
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
                pm.h3(new fd7((Object) am3Var, (Object) arrayList3, j, (Object) str, (Object) zl3Var, (byte) 6));
                return;
            case 7:
                in3 in3Var = (in3) this.b;
                HashSet hashSet = (HashSet) this.c;
                wm3 wm3Var = (wm3) this.d;
                int i11 = in3Var.w0;
                gg7 w1 = gg7.w1(i11);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    wi7 c0 = wi7.c0(i11);
                    try {
                        sQLiteDatabase = c0.b;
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
                                c0.p(e, true);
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
                pm.h3(wm3Var);
                return;
            case 8:
                ((gn3) this.b).a((bm6) this.d, (ArrayList) this.c);
                return;
            case 9:
                sn3 sn3Var = (sn3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                qn3 qn3Var = (qn3) this.d;
                sn3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                sn3Var.b();
                qn3Var.f(null, null);
                return;
            case 10:
                xo3 xo3Var = (xo3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                xo3Var.getClass();
                DictationAsr.F0(str4, str5);
                xo3Var.E(str4);
                return;
            case 11:
                xo3 xo3Var2 = (xo3) this.b;
                String str6 = (String) this.c;
                rn3 rn3Var = (rn3) this.d;
                if (xo3Var2.r == 4) {
                    xo3Var2.K(3);
                    xo3Var2.z(str6);
                    xo3Var2.w.e(rn3Var.a(), false);
                    xo3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                vq3 vq3Var = (vq3) this.b;
                Runnable runnable = (Runnable) this.c;
                uq3 uq3Var = (uq3) this.d;
                vq3Var.getClass();
                runnable.run();
                Utilities.e.b(new jf3(vq3Var, uq3Var, (byte) 23));
                return;
            case 13:
                ls3 ls3Var = (ls3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = ls3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = ls3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                mt3 mt3Var = (mt3) this.b;
                ((nt3) this.c).a(mt3Var.a, mt3Var.b, (Exception) this.d);
                return;
            case 15:
                mt3 mt3Var2 = (mt3) this.b;
                ((nt3) this.c).H(mt3Var2.a, mt3Var2.b, (ojh) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((by3) this.b).o((dpd) ((TLObject) this.c), (z77) this.d);
                return;
            case 19:
                ty3 ty3Var = (ty3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = ty3Var.w;
                uy3 uy3Var = ty3Var.R;
                ArrayList arrayList10 = ty3Var.s;
                if (TextUtils.equals(str7, ty3Var.L)) {
                    ty3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    ty3Var.H.clear();
                    ty3Var.n.clear();
                    ty3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof lpd) {
                        lpd lpdVar = (lpd) tLObject;
                        arrayList10.addAll(lpdVar.stickers);
                        ty3Var.y = lpdVar.stickers.size() + ty3Var.y;
                    }
                    ty3Var.M = ty3Var.L;
                    ty3Var.f();
                    ky3 ky3Var = uy3Var.b;
                    int i12 = ky3.r3;
                    ky3Var.I1(0, 0);
                    uy3Var.f.c(false);
                    uy3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                e33 e33Var = (e33) this.b;
                svh svhVar = (svh) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    cq4 a = ysh.a(e33Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    bq4 bq4Var = (bq4) a.a;
                    synchronized (bq4Var.c) {
                        try {
                            bq4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new oz3(svhVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    svhVar.a(th6);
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
                bf bfVar = (bf) this.c;
                jxb jxbVar = (jxb) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    bfVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(jxbVar.text)) {
                        bf u0 = sk.u0(externalActionActivity, rf6.M0(2131743233, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new ah(externalActionActivity, jxbVar, (byte) 9));
                        } else {
                            externalActionActivity.setResult(1, new Intent().putExtra("error", jxbVar.text));
                            externalActionActivity.finish();
                        }
                    } else if ("BOT_INVALID".equals(jxbVar.text) || "PUBLIC_KEY_REQUIRED".equals(jxbVar.text) || "PUBLIC_KEY_INVALID".equals(jxbVar.text) || "SCOPE_EMPTY".equals(jxbVar.text) || "PAYLOAD_EMPTY".equals(jxbVar.text)) {
                        externalActionActivity.setResult(1, new Intent().putExtra("error", jxbVar.text));
                        externalActionActivity.finish();
                    } else {
                        externalActionActivity.setResult(0);
                        externalActionActivity.finish();
                    }
                    return;
                } catch (Exception e7) {
                    qe4.g(e7, true);
                    return;
                }
            case 23:
                wi7 wi7Var2 = (wi7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                sbf sbfVar = (sbf) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = wi7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj4 = arrayList12.get(i13);
                            i13++;
                            arrayList14.add(Long.valueOf(((ha4) obj4).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                uxb a2 = uxb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (a2 != null) {
                                    int i14 = -1;
                                    while (i5 < arrayList12.size()) {
                                        if (a2.hash == ((ha4) arrayList12.get(i5)).b) {
                                            i14 = i5;
                                        }
                                        i5++;
                                    }
                                    if (i14 >= 0 && i14 < arrayList13.size()) {
                                        arrayList13.set(i14, a2);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e8) {
                        qe4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    pm.h3(new ly3(sbfVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                vc4 vc4Var = (vc4) this.b;
                zf7 zf7Var = (zf7) this.c;
                String str8 = (String) this.d;
                sc4.g.put(Long.valueOf(vc4Var.c), zf7Var);
                sc4.h(str8).b(vc4Var);
                return;
            case 25:
                vd4 vd4Var = (vd4) this.b;
                int[] iArr = (int[]) this.c;
                md4 md4Var = (md4) this.d;
                vd4Var.m = null;
                vd4Var.l = true;
                int i15 = iArr[0] - 1;
                iArr[0] = i15;
                if (i15 == 0) {
                    md4Var.run();
                    return;
                }
                return;
            case 26:
                wd4 wd4Var = (wd4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (wd4Var.X != 3 || wd4Var.z) {
                    fileArr[0] = wd4Var.G0;
                } else {
                    fileArr[0] = wd4Var.I0;
                }
                countDownLatch.countDown();
                return;
            case 27:
                le4 le4Var = (le4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = yf4.L;
                } else {
                    Integer num = (Integer) yf4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        i4 = num.intValue();
                    }
                }
                le4Var.b0(document, null, null, null, null, obj5, null, 0L, i4, le4.Q, 0L, false, 0);
                return;
            case 28:
                le4 le4Var2 = (le4) this.b;
                ne4 ne4Var = (ne4) this.c;
                wd4 wd4Var2 = (wd4) this.d;
                if (((ArrayList) ne4Var.d).remove(wd4Var2)) {
                    le4Var2.w.remove(wd4Var2.r);
                    ne4Var.b(wd4Var2.j);
                    return;
                }
                return;
            default:
                ye4 ye4Var = (ye4) this.b;
                File file = (File) this.c;
                xe4 xe4Var = (xe4) this.d;
                ye4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = ye4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, xe4Var.a);
                        sQLitePreparedStatement.bindInteger(3, xe4Var.b);
                        sQLitePreparedStatement.bindInteger(4, xe4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        qe4.g(e9, true);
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
