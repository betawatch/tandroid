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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v33(vi4 vi4Var, wq7 wq7Var, String str) {
        this.a = (byte) 23;
        this.b = vi4Var;
        this.d = wq7Var;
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
                cg1 cg1Var = (cg1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                t33 t33Var = (t33) cg1Var.f;
                t33Var.getClass();
                try {
                    ((tq4) t33Var.d.d).E(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = t33Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                m4c m4cVar = (m4c) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                z6c z6cVar = (z6c) this.d;
                m4cVar.setText(charSequence);
                f8c.X(m4cVar.getTextView(), d7c.v6, z6cVar);
                return;
            case 2:
                eq3 eq3Var = (eq3) this.b;
                jl1 jl1Var = (jl1) this.c;
                e eVar = (e) this.d;
                eq3Var.removeSelfFromStack();
                jl1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                eq3 eq3Var2 = (eq3) this.b;
                dq3 dq3Var = (dq3) this.c;
                int length = ((Object[]) this.d).length;
                eq3Var2.W4(dq3Var);
                sp3 sp3Var = eq3Var2.D0;
                if (sp3Var == null || sp3Var.getVisibility() != 0) {
                    return;
                }
                eq3Var2.D0.d();
                return;
            case 4:
                vp3 vp3Var = (vp3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ip7 ip7Var = (ip7) this.d;
                boolean z = zArr[0];
                eq3 eq3Var3 = vp3Var.b;
                if (z) {
                    eq3Var3.presentFragment(new bn4(ip7Var, null));
                    return;
                } else {
                    sn4.W0(eq3Var3, ip7Var, null);
                    return;
                }
            case 5:
                vq3 vq3Var = (vq3) this.b;
                qs7 qs7Var = (qs7) this.c;
                uq3 uq3Var = (uq3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = qs7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                rk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                cn.g3(new dn7((Object) vq3Var, (Object) arrayList3, j, (Object) str, (Object) uq3Var, (byte) 6));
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
                    ArrayList k0 = qs7Var.k0(arrayList4);
                    int size = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList4.get(i3);
                        i3++;
                        long longValue = ((Long) obj).longValue();
                        int size2 = k0.size();
                        int i4 = i2;
                        while (true) {
                            if (i2 < size2) {
                                Object obj2 = k0.get(i2);
                                i2++;
                                user = (TLRPC.User) obj2;
                                if (user != null) {
                                    arrayList = arrayList4;
                                    arrayList2 = k0;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    arrayList = arrayList4;
                                    arrayList2 = k0;
                                }
                                arrayList4 = arrayList;
                                k0 = arrayList2;
                            } else {
                                arrayList = arrayList4;
                                arrayList2 = k0;
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList3.add(user);
                        }
                        arrayList4 = arrayList;
                        i2 = i4;
                        k0 = arrayList2;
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
                cn.g3(new dn7((Object) vq3Var, (Object) arrayList3, j, (Object) str, (Object) uq3Var, (byte) 6));
                return;
            case 6:
                cs3 cs3Var = (cs3) this.b;
                HashSet hashSet = (HashSet) this.c;
                sr3 sr3Var = (sr3) this.d;
                int i5 = cs3Var.w0;
                cq7 w1 = cq7.w1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    qs7 a0 = qs7.a0(i5);
                    try {
                        sQLiteDatabase = a0.b;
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
                                a0.p(e, true);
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
                cn.g3(sr3Var);
                return;
            case 7:
                ((as3) this.b).a((jv6) this.d, (ArrayList) this.c);
                return;
            case 8:
                ms3 ms3Var = (ms3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                ks3 ks3Var = (ks3) this.d;
                ms3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                ms3Var.b();
                ks3Var.d(null, null);
                return;
            case 9:
                st3 st3Var = (st3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                st3Var.getClass();
                DictationAsr.F0(str4, str5);
                st3Var.D(str4);
                return;
            case 10:
                st3 st3Var2 = (st3) this.b;
                String str6 = (String) this.c;
                ls3 ls3Var = (ls3) this.d;
                if (st3Var2.r == 4) {
                    st3Var2.J(3);
                    st3Var2.y(str6);
                    st3Var2.w.e(ls3Var.a(), false);
                    st3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                pv3 pv3Var = (pv3) this.b;
                Runnable runnable = (Runnable) this.c;
                ov3 ov3Var = (ov3) this.d;
                pv3Var.getClass();
                runnable.run();
                Utilities.e.b(new bk3(pv3Var, ov3Var, (byte) 23));
                return;
            case 12:
                gx3 gx3Var = (gx3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = gx3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = gx3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 13:
                gy3 gy3Var = (gy3) this.b;
                ((hy3) this.c).a(gy3Var.a, gy3Var.b, (Exception) this.d);
                return;
            case 14:
                gy3 gy3Var2 = (gy3) this.b;
                ((hy3) this.c).m(gy3Var2.a, gy3Var2.b, (f6g) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((w24) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (qh7) this.d);
                return;
            case 18:
                p34 p34Var = (p34) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = p34Var.w;
                q34 q34Var = p34Var.R;
                ArrayList arrayList10 = p34Var.s;
                if (TextUtils.equals(str7, p34Var.L)) {
                    p34Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    p34Var.H.clear();
                    p34Var.n.clear();
                    p34Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        p34Var.y = tL_messages_stickers.stickers.size() + p34Var.y;
                    }
                    p34Var.M = p34Var.L;
                    p34Var.f();
                    f34 f34Var = q34Var.b;
                    int i6 = f34.r3;
                    f34Var.I1(0, 0);
                    q34Var.f.c(false);
                    q34Var.e.n(false);
                    return;
                }
                return;
            case 19:
                h73 h73Var = (h73) this.b;
                j7f j7fVar = (j7f) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    sw4 a = k5f.a(h73Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    rw4 rw4Var = (rw4) a.a;
                    synchronized (rw4Var.c) {
                        try {
                            rw4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new k44(j7fVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    j7fVar.a(th6);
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
                ef efVar = (ef) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    efVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ef u0 = el.u0(externalActionActivity, uo6.M0(2131743269, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new ch(externalActionActivity, tL_error, (byte) 9));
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
                    rk4.g(e6, true);
                    return;
                }
            case 22:
                qs7 qs7Var2 = (qs7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ooc oocVar = (ooc) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = qs7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((cg4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i8 = -1;
                                    while (i2 < arrayList12.size()) {
                                        if (TLdeserialize.hash == ((cg4) arrayList12.get(i2)).b) {
                                            i8 = i2;
                                        }
                                        i2++;
                                    }
                                    if (i8 >= 0 && i8 < arrayList13.size()) {
                                        arrayList13.set(i8, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e7) {
                        rk4.g(e7, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    cn.g3(new h34(oocVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                vi4 vi4Var = (vi4) this.b;
                wq7 wq7Var = (wq7) this.d;
                String str8 = (String) this.c;
                si4.g.put(Long.valueOf(vi4Var.c), wq7Var);
                si4.h(str8).b(vi4Var);
                return;
            case 24:
                vj4 vj4Var = (vj4) this.b;
                int[] iArr = (int[]) this.c;
                mj4 mj4Var = (mj4) this.d;
                vj4Var.l = null;
                vj4Var.k = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    mj4Var.run();
                    return;
                }
                return;
            case 25:
                wj4 wj4Var = (wj4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (wj4Var.Z != 3 || wj4Var.A) {
                    fileArr[0] = wj4Var.K0;
                } else {
                    fileArr[0] = wj4Var.M0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                mk4 mk4Var = (mk4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = zl4.L;
                } else {
                    Integer num = (Integer) zl4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                mk4Var.b0(document, null, null, null, null, obj4, null, 0L, b2, mk4.Q, 0L, false, 0);
                return;
            case 27:
                mk4 mk4Var2 = (mk4) this.b;
                ok4 ok4Var = (ok4) this.c;
                wj4 wj4Var2 = (wj4) this.d;
                if (((ArrayList) ok4Var.d).remove(wj4Var2)) {
                    mk4Var2.w.remove(wj4Var2.s);
                    ok4Var.b(wj4Var2.j);
                    return;
                }
                return;
            case 28:
                zk4 zk4Var = (zk4) this.b;
                File file = (File) this.c;
                yk4 yk4Var = (yk4) this.d;
                zk4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = zk4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, yk4Var.a);
                        sQLitePreparedStatement.bindInteger(3, yk4Var.b);
                        sQLitePreparedStatement.bindInteger(4, yk4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e8) {
                        rk4.g(e8, true);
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
                eo4 eo4Var = (eo4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                eo4Var.getClass();
                eo4.F0(tL_error2, eo4Var, b61.b0(eo4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    cq7.g1().edit().putBoolean("n_0", true).apply();
                    eo4Var.getMessagesController().p3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    bn4 bn4Var = new bn4(eo4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    bn4Var.y = new fn4(eo4Var, b2);
                    bn4Var.x = new fn4(eo4Var, b);
                    eo4Var.presentFragment(bn4Var);
                    cn.h3(new jn4(eo4Var, tL_chatlists_exportedChatlistInvite, b), 200L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ v33(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
