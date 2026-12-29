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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ex2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ex2(Object obj, Object obj2, Object obj3, byte b) {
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
        k2d k2dVar;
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
                jx2 jx2Var = (jx2) this.b;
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
                        s3d s3dVar = new s3d();
                        b0c b0cVar = (b0c) obj;
                        if (b0cVar != null) {
                            h3d h3dVar = b0cVar.status;
                            if (h3dVar instanceof p3d) {
                                h3dVar.expires = h3dVar.by_me ? -1000 : -100;
                            } else if (h3dVar instanceof l3d) {
                                h3dVar.expires = h3dVar.by_me ? -1001 : -101;
                            } else if (h3dVar instanceof j3d) {
                                h3dVar.expires = h3dVar.by_me ? -1002 : -102;
                            }
                            k2d b2 = jx2Var.getMessagesController().b2(Long.valueOf(b0cVar.user_id));
                            if (b2 != null) {
                                b2.status = b0cVar.status;
                            }
                            s3dVar.status = b0cVar.status;
                            arrayList.add(s3dVar);
                        }
                    }
                    i = 1;
                    jx2Var.getMessagesStorage().s2(arrayList, true);
                }
                ex7 notificationCenter = jx2Var.getNotificationCenter();
                int i7 = mk7.A5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                qe1 qe1Var = (qe1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                u03 u03Var = (u03) qe1Var.f;
                u03Var.getClass();
                try {
                    ((tm4) u03Var.d.d).N(str2, str3);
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
                fje fjeVar = (fje) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                ule uleVar = (ule) this.d;
                fjeVar.setText(charSequence);
                ane.X(fjeVar.getTextView(), yle.v6, uleVar);
                return;
            case 3:
                an3 an3Var = (an3) this.b;
                vj1 vj1Var = (vj1) this.c;
                e eVar = (e) this.d;
                an3Var.removeSelfFromStack();
                vj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                an3 an3Var2 = (an3) this.b;
                zm3 zm3Var = (zm3) this.c;
                int length = ((Object[]) this.d).length;
                an3Var2.W4(zm3Var);
                om3 om3Var = an3Var2.D0;
                if (om3Var == null || om3Var.getVisibility() != 0) {
                    return;
                }
                an3Var2.D0.d();
                return;
            case 5:
                rm3 rm3Var = (rm3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                sj7 sj7Var = (sj7) this.d;
                boolean z2 = zArr[0];
                an3 an3Var3 = rm3Var.b;
                if (z2) {
                    an3Var3.presentFragment(new fj4(sj7Var, null));
                    return;
                } else {
                    wj4.W0(an3Var3, sj7Var, null);
                    return;
                }
            case 6:
                rn3 rn3Var = (rn3) this.b;
                cn7 cn7Var = (cn7) this.c;
                qn3 qn3Var = (qn3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = cn7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        ug4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        nm.h3(new sh7((Object) rn3Var, (Object) arrayList3, j, (Object) str, (Object) qn3Var, (byte) 6));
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
                    ArrayList m0 = cn7Var.m0(arrayList4);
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
                                k2dVar = (k2d) obj3;
                                if (k2dVar != null) {
                                    i2 = i10;
                                    if (k2dVar.id == longValue) {
                                    }
                                } else {
                                    i2 = i10;
                                }
                                i5 = i2;
                            } else {
                                k2dVar = null;
                            }
                        }
                        if (k2dVar != null) {
                            arrayList3.add(k2dVar);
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
                nm.h3(new sh7((Object) rn3Var, (Object) arrayList3, j, (Object) str, (Object) qn3Var, (byte) 6));
                return;
            case 7:
                yo3 yo3Var = (yo3) this.b;
                HashSet hashSet = (HashSet) this.c;
                oo3 oo3Var = (oo3) this.d;
                int i11 = yo3Var.w0;
                mk7 w1 = mk7.w1(i11);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? w1.V : w1.U;
                    cn7 c0 = cn7.c0(i11);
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
                nm.h3(oo3Var);
                return;
            case 8:
                ((wo3) this.b).a((sp6) this.d, (ArrayList) this.c);
                return;
            case 9:
                ip3 ip3Var = (ip3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                gp3 gp3Var = (gp3) this.d;
                ip3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                ip3Var.b();
                gp3Var.d(null, null);
                return;
            case 10:
                nq3 nq3Var = (nq3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                nq3Var.getClass();
                DictationAsr.F0(str4, str5);
                nq3Var.D(str4);
                return;
            case 11:
                nq3 nq3Var2 = (nq3) this.b;
                String str6 = (String) this.c;
                hp3 hp3Var = (hp3) this.d;
                if (nq3Var2.r == 4) {
                    nq3Var2.K(3);
                    nq3Var2.x(str6);
                    nq3Var2.w.e(hp3Var.a(), false);
                    nq3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                ls3 ls3Var = (ls3) this.b;
                Runnable runnable = (Runnable) this.c;
                ks3 ks3Var = (ks3) this.d;
                ls3Var.getClass();
                runnable.run();
                Utilities.e.b(new ah3(ls3Var, ks3Var, (byte) 23));
                return;
            case 13:
                bu3 bu3Var = (bu3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = bu3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = bu3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                cv3 cv3Var = (cv3) this.b;
                ((dv3) this.c).a(cv3Var.a, cv3Var.b, (Exception) this.d);
                return;
            case 15:
                cv3 cv3Var2 = (cv3) this.b;
                ((dv3) this.c).x(cv3Var2.a, cv3Var2.b, (lo7) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((sz3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (dc7) this.d);
                return;
            case 19:
                k04 k04Var = (k04) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = k04Var.w;
                l04 l04Var = k04Var.R;
                ArrayList arrayList10 = k04Var.s;
                if (TextUtils.equals(str7, k04Var.L)) {
                    k04Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    k04Var.H.clear();
                    k04Var.n.clear();
                    k04Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof ygd) {
                        ygd ygdVar = (ygd) tLObject;
                        arrayList10.addAll(ygdVar.stickers);
                        k04Var.y = ygdVar.stickers.size() + k04Var.y;
                    }
                    k04Var.M = k04Var.L;
                    k04Var.f();
                    b04 b04Var = l04Var.b;
                    int i12 = b04.r3;
                    b04Var.I1(0, 0);
                    l04Var.f.c(false);
                    l04Var.e.n(false);
                    return;
                }
                return;
            case 20:
                t43 t43Var = (t43) this.b;
                pmh pmhVar = (pmh) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    qs4 a = mkh.a(t43Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    ps4 ps4Var = (ps4) a.a;
                    synchronized (ps4Var.c) {
                        try {
                            ps4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new f14(pmhVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    pmhVar.a(th6);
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
                ze zeVar = (ze) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    zeVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ze u0 = qk.u0(externalActionActivity, fj6.M0(2131743235, null), true);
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
                } catch (Exception e7) {
                    ug4.g(e7, true);
                    return;
                }
            case 23:
                cn7 cn7Var2 = (cn7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                k3f k3fVar = (k3f) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj4 = arrayList12.get(i13);
                            i13++;
                            arrayList14.add(Long.valueOf(((ic4) obj4).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                x2c a2 = x2c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (a2 != null) {
                                    int i14 = -1;
                                    while (i5 < arrayList12.size()) {
                                        if (a2.hash == ((ic4) arrayList12.get(i5)).b) {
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
                        ug4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    nm.h3(new c04(k3fVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                ye4 ye4Var = (ye4) this.b;
                fk7 fk7Var = (fk7) this.c;
                String str8 = (String) this.d;
                ve4.g.put(Long.valueOf(ye4Var.c), fk7Var);
                ve4.h(str8).b(ye4Var);
                return;
            case 25:
                zf4 zf4Var = (zf4) this.b;
                int[] iArr = (int[]) this.c;
                qf4 qf4Var = (qf4) this.d;
                zf4Var.m = null;
                zf4Var.l = true;
                int i15 = iArr[0] - 1;
                iArr[0] = i15;
                if (i15 == 0) {
                    qf4Var.run();
                    return;
                }
                return;
            case 26:
                ag4 ag4Var = (ag4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (ag4Var.X != 3 || ag4Var.z) {
                    fileArr[0] = ag4Var.G0;
                } else {
                    fileArr[0] = ag4Var.I0;
                }
                countDownLatch.countDown();
                return;
            case 27:
                pg4 pg4Var = (pg4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = ci4.L;
                } else {
                    Integer num = (Integer) ci4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        i4 = num.intValue();
                    }
                }
                pg4Var.b0(document, null, null, null, null, obj5, null, 0L, i4, pg4.Q, 0L, false, 0);
                return;
            case 28:
                pg4 pg4Var2 = (pg4) this.b;
                rg4 rg4Var = (rg4) this.c;
                ag4 ag4Var2 = (ag4) this.d;
                if (((ArrayList) rg4Var.d).remove(ag4Var2)) {
                    pg4Var2.w.remove(ag4Var2.r);
                    rg4Var.b(ag4Var2.j);
                    return;
                }
                return;
            default:
                ch4 ch4Var = (ch4) this.b;
                File file = (File) this.c;
                bh4 bh4Var = (bh4) this.d;
                ch4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = ch4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, bh4Var.a);
                        sQLitePreparedStatement.bindInteger(3, bh4Var.b);
                        sQLitePreparedStatement.bindInteger(4, bh4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        ug4.g(e9, true);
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
