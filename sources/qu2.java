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
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qu2(Object obj, Object obj2, Object obj3, byte b) {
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
        w8d w8dVar;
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
                wu2 wu2Var = (wu2) this.b;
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
                        iad iadVar = new iad();
                        tpb tpbVar = (tpb) obj;
                        if (tpbVar != null) {
                            x9d x9dVar = tpbVar.status;
                            if (x9dVar instanceof fad) {
                                x9dVar.expires = x9dVar.by_me ? -1000 : -100;
                            } else if (x9dVar instanceof bad) {
                                x9dVar.expires = x9dVar.by_me ? -1001 : -101;
                            } else if (x9dVar instanceof z9d) {
                                x9dVar.expires = x9dVar.by_me ? -1002 : -102;
                            }
                            w8d b2 = wu2Var.getMessagesController().b2(Long.valueOf(tpbVar.user_id));
                            if (b2 != null) {
                                b2.status = tpbVar.status;
                            }
                            iadVar.status = tpbVar.status;
                            arrayList.add(iadVar);
                        }
                    }
                    i = 1;
                    wu2Var.getMessagesStorage().s2(arrayList, true);
                }
                jq7 notificationCenter = wu2Var.getNotificationCenter();
                int i7 = rd7.A5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                vd1 vd1Var = (vd1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                fy2 fy2Var = (fy2) vd1Var.f;
                fy2Var.getClass();
                try {
                    ((mi4) fy2Var.d.d).m0(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = fy2Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                mse mseVar = (mse) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                ave aveVar = (ave) this.d;
                mseVar.setText(charSequence);
                fwe.X(mseVar.getTextView(), eve.v6, aveVar);
                return;
            case 3:
                dk3 dk3Var = (dk3) this.b;
                xi1 xi1Var = (xi1) this.c;
                e eVar = (e) this.d;
                dk3Var.removeSelfFromStack();
                xi1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                dk3 dk3Var2 = (dk3) this.b;
                ck3 ck3Var = (ck3) this.c;
                int length = ((Object[]) this.d).length;
                dk3Var2.W4(ck3Var);
                sj3 sj3Var = dk3Var2.D0;
                if (sj3Var == null || sj3Var.getVisibility() != 0) {
                    return;
                }
                dk3Var2.D0.d();
                return;
            case 5:
                nf3 nf3Var = (nf3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xc7 xc7Var = (xc7) this.d;
                boolean z2 = zArr[0];
                dk3 dk3Var3 = (dk3) nf3Var.c;
                if (z2) {
                    dk3Var3.presentFragment(new gf4(xc7Var, null));
                    return;
                } else {
                    wf4.W0(dk3Var3, xc7Var, null);
                    return;
                }
            case 6:
                uk3 uk3Var = (uk3) this.b;
                hg7 hg7Var = (hg7) this.c;
                tk3 tk3Var = (tk3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = hg7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        xc4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        pm.h3(new sa7((Object) uk3Var, (Object) arrayList3, j, (Object) str, (Object) tk3Var, (byte) 6));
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
                    ArrayList m0 = hg7Var.m0(arrayList4);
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
                                w8dVar = (w8d) obj3;
                                if (w8dVar != null) {
                                    i2 = i10;
                                    if (w8dVar.id == longValue) {
                                    }
                                } else {
                                    i2 = i10;
                                }
                                i5 = i2;
                            } else {
                                w8dVar = null;
                            }
                        }
                        if (w8dVar != null) {
                            arrayList3.add(w8dVar);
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
                pm.h3(new sa7((Object) uk3Var, (Object) arrayList3, j, (Object) str, (Object) tk3Var, (byte) 6));
                return;
            case 7:
                ((zl3) this.b).c((xj6) this.d, (ArrayList) this.c);
                return;
            case 8:
                uw9 uw9Var = (uw9) this.b;
                HashSet hashSet = (HashSet) this.c;
                ql3 ql3Var = (ql3) this.d;
                int i11 = uw9Var.w0;
                rd7 w1 = rd7.w1(i11);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    hg7 c0 = hg7.c0(i11);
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
                pm.h3(ql3Var);
                return;
            case 9:
                a29 a29Var = (a29) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                im3 im3Var = (im3) this.d;
                a29Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                a29Var.b();
                im3Var.f(null, null);
                return;
            case 10:
                on3 on3Var = (on3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                on3Var.getClass();
                DictationAsr.D0(str4, str5);
                on3Var.E(str4);
                return;
            case 11:
                on3 on3Var2 = (on3) this.b;
                String str6 = (String) this.c;
                jm3 jm3Var = (jm3) this.d;
                if (on3Var2.r == 4) {
                    on3Var2.K(3);
                    on3Var2.z(str6);
                    on3Var2.w.e(jm3Var.a(), false);
                    on3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                mp3 mp3Var = (mp3) this.b;
                Runnable runnable = (Runnable) this.c;
                lp3 lp3Var = (lp3) this.d;
                mp3Var.getClass();
                runnable.run();
                Utilities.e.b(new fe3(mp3Var, lp3Var, (byte) 23));
                return;
            case 13:
                cr3 cr3Var = (cr3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = cr3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = cr3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                cs3 cs3Var = (cs3) this.b;
                ((ds3) this.c).a(cs3Var.a, cs3Var.b, (Exception) this.d);
                return;
            case 15:
                cs3 cs3Var2 = (cs3) this.b;
                ((ds3) this.c).H(cs3Var2.a, cs3Var2.b, (hjh) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((pw3) this.b).o((jpd) ((TLObject) this.c), (n57) this.d);
                return;
            case 19:
                gx3 gx3Var = (gx3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = gx3Var.w;
                hx3 hx3Var = gx3Var.R;
                ArrayList arrayList10 = gx3Var.s;
                if (TextUtils.equals(str7, gx3Var.L)) {
                    gx3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    gx3Var.H.clear();
                    gx3Var.n.clear();
                    gx3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof rpd) {
                        rpd rpdVar = (rpd) tLObject;
                        arrayList10.addAll(rpdVar.stickers);
                        gx3Var.y = rpdVar.stickers.size() + gx3Var.y;
                    }
                    gx3Var.M = gx3Var.L;
                    gx3Var.f();
                    xw3 xw3Var = hx3Var.b;
                    int i12 = xw3.r3;
                    xw3Var.I1(0, 0);
                    hx3Var.f.c(false);
                    hx3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                jl0 jl0Var = (jl0) this.b;
                vvh vvhVar = (vvh) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    io4 a = wsh.a(jl0Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    ho4 ho4Var = (ho4) a.a;
                    synchronized (ho4Var.c) {
                        try {
                            ho4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new by3(vvhVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    vvhVar.a(th6);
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
                bvb bvbVar = (bvb) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    bfVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(bvbVar.text)) {
                        bf u0 = sk.u0(externalActionActivity, md6.M0(2131743171, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new ch(externalActionActivity, bvbVar, (byte) 9));
                        } else {
                            externalActionActivity.setResult(1, new Intent().putExtra("error", bvbVar.text));
                            externalActionActivity.finish();
                        }
                    } else if ("BOT_INVALID".equals(bvbVar.text) || "PUBLIC_KEY_REQUIRED".equals(bvbVar.text) || "PUBLIC_KEY_INVALID".equals(bvbVar.text) || "SCOPE_EMPTY".equals(bvbVar.text) || "PAYLOAD_EMPTY".equals(bvbVar.text)) {
                        externalActionActivity.setResult(1, new Intent().putExtra("error", bvbVar.text));
                        externalActionActivity.finish();
                    } else {
                        externalActionActivity.setResult(0);
                        externalActionActivity.finish();
                    }
                    return;
                } catch (Exception e7) {
                    xc4.g(e7, true);
                    return;
                }
            case 23:
                hg7 hg7Var2 = (hg7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                tbf tbfVar = (tbf) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = hg7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj4 = arrayList12.get(i13);
                            i13++;
                            arrayList14.add(Long.valueOf(((p84) obj4).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                mvb a2 = mvb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (a2 != null) {
                                    int i14 = -1;
                                    while (i5 < arrayList12.size()) {
                                        if (a2.hash == ((p84) arrayList12.get(i5)).b) {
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
                        xc4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    pm.h3(new yw3(tbfVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                db4 db4Var = (db4) this.b;
                kd7 kd7Var = (kd7) this.c;
                String str8 = (String) this.d;
                ab4.g.put(Long.valueOf(db4Var.c), kd7Var);
                ab4.h(str8).b(db4Var);
                return;
            case 25:
                cc4 cc4Var = (cc4) this.b;
                int[] iArr = (int[]) this.c;
                tb4 tb4Var = (tb4) this.d;
                cc4Var.m = null;
                cc4Var.l = true;
                int i15 = iArr[0] - 1;
                iArr[0] = i15;
                if (i15 == 0) {
                    tb4Var.run();
                    return;
                }
                return;
            case 26:
                dc4 dc4Var = (dc4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (dc4Var.X != 3 || dc4Var.z) {
                    fileArr[0] = dc4Var.G0;
                } else {
                    fileArr[0] = dc4Var.I0;
                }
                countDownLatch.countDown();
                return;
            case 27:
                sc4 sc4Var = (sc4) this.b;
                dsb dsbVar = (dsb) this.c;
                Object obj5 = this.d;
                if (dsbVar == null) {
                    ConcurrentHashMap concurrentHashMap2 = fe4.L;
                } else {
                    Integer num = (Integer) fe4.M.get(Long.valueOf(dsbVar.id));
                    if (num != null) {
                        i4 = num.intValue();
                    }
                }
                sc4Var.b0(dsbVar, null, null, null, null, obj5, null, 0L, i4, sc4.Q, 0L, false, 0);
                return;
            case 28:
                sc4 sc4Var2 = (sc4) this.b;
                uc4 uc4Var = (uc4) this.c;
                dc4 dc4Var2 = (dc4) this.d;
                if (((ArrayList) uc4Var.d).remove(dc4Var2)) {
                    sc4Var2.w.remove(dc4Var2.r);
                    uc4Var.b(dc4Var2.j);
                    return;
                }
                return;
            default:
                fd4 fd4Var = (fd4) this.b;
                File file = (File) this.c;
                ed4 ed4Var = (ed4) this.d;
                fd4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = fd4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, ed4Var.a);
                        sQLitePreparedStatement.bindInteger(3, ed4Var.b);
                        sQLitePreparedStatement.bindInteger(4, ed4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        xc4.g(e9, true);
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
