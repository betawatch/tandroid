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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o33(pi4 pi4Var, qq7 qq7Var, String str) {
        this.a = (byte) 23;
        this.b = pi4Var;
        this.d = qq7Var;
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
                xf1 xf1Var = (xf1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                m33 m33Var = (m33) xf1Var.f;
                m33Var.getClass();
                try {
                    ((lq4) m33Var.d.d).F(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = m33Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                ond ondVar = (ond) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                bqd bqdVar = (bqd) this.d;
                ondVar.setText(charSequence);
                hrd.X(ondVar.getTextView(), fqd.v6, bqdVar);
                return;
            case 2:
                yp3 yp3Var = (yp3) this.b;
                el1 el1Var = (el1) this.c;
                e eVar = (e) this.d;
                yp3Var.removeSelfFromStack();
                el1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                yp3 yp3Var2 = (yp3) this.b;
                xp3 xp3Var = (xp3) this.c;
                int length = ((Object[]) this.d).length;
                yp3Var2.W4(xp3Var);
                mp3 mp3Var = yp3Var2.D0;
                if (mp3Var == null || mp3Var.getVisibility() != 0) {
                    return;
                }
                yp3Var2.D0.d();
                return;
            case 4:
                pp3 pp3Var = (pp3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cp7 cp7Var = (cp7) this.d;
                boolean z = zArr[0];
                yp3 yp3Var3 = pp3Var.b;
                if (z) {
                    yp3Var3.presentFragment(new vm4(cp7Var, null));
                    return;
                } else {
                    mn4.W0(yp3Var3, cp7Var, null);
                    return;
                }
            case 5:
                pq3 pq3Var = (pq3) this.b;
                ms7 ms7Var = (ms7) this.c;
                oq3 oq3Var = (oq3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = ms7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                lk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                an.h3(new fn7((Object) pq3Var, (Object) arrayList3, j, (Object) str, (Object) oq3Var, (byte) 6));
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
                    ArrayList l0 = ms7Var.l0(arrayList4);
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
                an.h3(new fn7((Object) pq3Var, (Object) arrayList3, j, (Object) str, (Object) oq3Var, (byte) 6));
                return;
            case 6:
                xr3 xr3Var = (xr3) this.b;
                HashSet hashSet = (HashSet) this.c;
                mr3 mr3Var = (mr3) this.d;
                int i5 = xr3Var.w0;
                wp7 w1 = wp7.w1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    ms7 b0 = ms7.b0(i5);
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
                an.h3(mr3Var);
                return;
            case 7:
                ((vr3) this.b).a((dv6) this.d, (ArrayList) this.c);
                return;
            case 8:
                hs3 hs3Var = (hs3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                fs3 fs3Var = (fs3) this.d;
                hs3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                hs3Var.b();
                fs3Var.d(null, null);
                return;
            case 9:
                mt3 mt3Var = (mt3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                mt3Var.getClass();
                DictationAsr.F0(str4, str5);
                mt3Var.D(str4);
                return;
            case 10:
                mt3 mt3Var2 = (mt3) this.b;
                String str6 = (String) this.c;
                gs3 gs3Var = (gs3) this.d;
                if (mt3Var2.r == 4) {
                    mt3Var2.J(3);
                    mt3Var2.y(str6);
                    mt3Var2.w.e(gs3Var.a(), false);
                    mt3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                kv3 kv3Var = (kv3) this.b;
                Runnable runnable = (Runnable) this.c;
                jv3 jv3Var = (jv3) this.d;
                kv3Var.getClass();
                runnable.run();
                Utilities.e.b(new tj3(kv3Var, jv3Var, (byte) 23));
                return;
            case 12:
                bx3 bx3Var = (bx3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = bx3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = bx3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 13:
                by3 by3Var = (by3) this.b;
                ((cy3) this.c).a(by3Var.a, by3Var.b, (Exception) this.d);
                return;
            case 14:
                by3 by3Var2 = (by3) this.b;
                ((cy3) this.c).m(by3Var2.a, by3Var2.b, (gph) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((s24) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (hh7) this.d);
                return;
            case 18:
                l34 l34Var = (l34) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = l34Var.w;
                m34 m34Var = l34Var.R;
                ArrayList arrayList10 = l34Var.s;
                if (TextUtils.equals(str7, l34Var.L)) {
                    l34Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    l34Var.H.clear();
                    l34Var.n.clear();
                    l34Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof imc) {
                        imc imcVar = (imc) tLObject;
                        arrayList10.addAll(imcVar.stickers);
                        l34Var.y = imcVar.stickers.size() + l34Var.y;
                    }
                    l34Var.M = l34Var.L;
                    l34Var.f();
                    b34 b34Var = m34Var.b;
                    int i6 = b34.r3;
                    b34Var.I1(0, 0);
                    m34Var.f.c(false);
                    m34Var.e.n(false);
                    return;
                }
                return;
            case 19:
                om0 om0Var = (om0) this.b;
                nqg nqgVar = (nqg) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    nw4 a = pog.a(om0Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    mw4 mw4Var = (mw4) a.a;
                    synchronized (mw4Var.c) {
                        try {
                            mw4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new g44(nqgVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    nqgVar.a(th6);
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
                        df u0 = dl.u0(externalActionActivity, oo6.M0(2131743269, null), true);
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
                    lk4.g(e6, true);
                    return;
                }
            case 22:
                ms7 ms7Var2 = (ms7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                p7e p7eVar = (p7e) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = ms7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((wf4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                v1c a2 = v1c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (a2 != null) {
                                    int i8 = -1;
                                    while (i2 < arrayList12.size()) {
                                        if (a2.hash == ((wf4) arrayList12.get(i2)).b) {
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
                        lk4.g(e7, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    an.h3(new d34(p7eVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                pi4 pi4Var = (pi4) this.b;
                qq7 qq7Var = (qq7) this.d;
                String str8 = (String) this.c;
                mi4.g.put(Long.valueOf(pi4Var.c), qq7Var);
                mi4.h(str8).b(pi4Var);
                return;
            case 24:
                pj4 pj4Var = (pj4) this.b;
                int[] iArr = (int[]) this.c;
                gj4 gj4Var = (gj4) this.d;
                pj4Var.l = null;
                pj4Var.k = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    gj4Var.run();
                    return;
                }
                return;
            case 25:
                qj4 qj4Var = (qj4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (qj4Var.Z != 3 || qj4Var.A) {
                    fileArr[0] = qj4Var.K0;
                } else {
                    fileArr[0] = qj4Var.M0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                gk4 gk4Var = (gk4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = tl4.L;
                } else {
                    Integer num = (Integer) tl4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                gk4Var.b0(document, null, null, null, null, obj4, null, 0L, b2, gk4.Q, 0L, false, 0);
                return;
            case 27:
                gk4 gk4Var2 = (gk4) this.b;
                ik4 ik4Var = (ik4) this.c;
                qj4 qj4Var2 = (qj4) this.d;
                if (((ArrayList) ik4Var.d).remove(qj4Var2)) {
                    gk4Var2.w.remove(qj4Var2.s);
                    ik4Var.b(qj4Var2.j);
                    return;
                }
                return;
            case 28:
                tk4 tk4Var = (tk4) this.b;
                File file = (File) this.c;
                sk4 sk4Var = (sk4) this.d;
                tk4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = tk4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, sk4Var.a);
                        sQLitePreparedStatement.bindInteger(3, sk4Var.b);
                        sQLitePreparedStatement.bindInteger(4, sk4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e8) {
                        lk4.g(e8, true);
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
                yn4 yn4Var = (yn4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                yn4Var.getClass();
                yn4.F0(tL_error2, yn4Var, w51.b0(yn4Var));
                if (tLObject2 instanceof ohc) {
                    wp7.g1().edit().putBoolean("n_0", true).apply();
                    yn4Var.getMessagesController().p3(true, null);
                    ohc ohcVar = (ohc) tLObject2;
                    vm4 vm4Var = new vm4(yn4Var.r, ohcVar.invite);
                    vm4Var.y = new zm4(yn4Var, b2);
                    vm4Var.x = new zm4(yn4Var, b);
                    yn4Var.presentFragment(vm4Var);
                    an.i3(new dn4(yn4Var, ohcVar, b), 200L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ o33(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
