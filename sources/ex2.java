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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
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
                            TLRPC.User X1 = jx2Var.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList.add(tL_user);
                        }
                    }
                    i = 1;
                    jx2Var.getMessagesStorage().n2(arrayList, true);
                }
                es7 notificationCenter = jx2Var.getNotificationCenter();
                int i6 = ah7.u5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                ae1 ae1Var = (ae1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                v03 v03Var = (v03) ae1Var.f;
                v03Var.getClass();
                try {
                    ((qk4) v03Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = v03Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                grb grbVar = (grb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                stb stbVar = (stb) this.d;
                grbVar.setText(charSequence);
                uub.X(grbVar.getTextView(), wtb.B6, stbVar);
                return;
            case 3:
                sl3 sl3Var = (sl3) this.b;
                ij1 ij1Var = (ij1) this.c;
                e eVar = (e) this.d;
                sl3Var.removeSelfFromStack();
                ij1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                sl3 sl3Var2 = (sl3) this.b;
                rl3 rl3Var = (rl3) this.c;
                int length = ((Object[]) this.d).length;
                sl3Var2.O4(rl3Var);
                gl3 gl3Var = sl3Var2.A0;
                if (gl3Var == null || gl3Var.getVisibility() != 0) {
                    return;
                }
                sl3Var2.A0.d();
                return;
            case 5:
                jl3 jl3Var = (jl3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                gg7 gg7Var = (gg7) this.d;
                boolean z2 = zArr[0];
                sl3 sl3Var3 = jl3Var.b;
                if (z2) {
                    sl3Var3.presentFragment(new dh4(gg7Var, null));
                    return;
                } else {
                    th4.V0(sl3Var3, gg7Var, null);
                    return;
                }
            case 6:
                jm3 jm3Var = (jm3) this.b;
                pj7 pj7Var = (pj7) this.c;
                im3 im3Var = (im3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = pj7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        ve4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        pl.e3(new ce7((Object) jm3Var, (Object) arrayList3, j, (Object) str, (Object) im3Var, (byte) 6));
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
                    ArrayList k0 = pj7Var.k0(arrayList4);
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
                pl.e3(new ce7((Object) jm3Var, (Object) arrayList3, j, (Object) str, (Object) im3Var, (byte) 6));
                return;
            case 7:
                rn3 rn3Var = (rn3) this.b;
                HashSet hashSet = (HashSet) this.c;
                hn3 hn3Var = (hn3) this.d;
                int i10 = rn3Var.t0;
                ah7 s1 = ah7.s1(i10);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.S : s1.R;
                    pj7 a0 = pj7.a0(i10);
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
                pl.e3(hn3Var);
                return;
            case 8:
                ((pn3) this.b).a((bm6) this.d, (ArrayList) this.c);
                return;
            case 9:
                bo3 bo3Var = (bo3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                zn3 zn3Var = (zn3) this.d;
                bo3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                bo3Var.b();
                zn3Var.c(null, null);
                return;
            case 10:
                dp3 dp3Var = (dp3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                dp3Var.getClass();
                DictationAsr.l0(str4, str5);
                dp3Var.D(str4);
                return;
            case 11:
                dp3 dp3Var2 = (dp3) this.b;
                String str6 = (String) this.c;
                ao3 ao3Var = (ao3) this.d;
                if (dp3Var2.r == 4) {
                    dp3Var2.J(3);
                    dp3Var2.y(str6);
                    dp3Var2.w.e(ao3Var.a(), false);
                    dp3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                xq3 xq3Var = (xq3) this.b;
                Runnable runnable = (Runnable) this.c;
                wq3 wq3Var = (wq3) this.d;
                xq3Var.getClass();
                runnable.run();
                Utilities.e.b(new vi3(xq3Var, wq3Var, (byte) 21));
                return;
            case 13:
                ns3 ns3Var = (ns3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = ns3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = ns3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                ot3 ot3Var = (ot3) this.b;
                ((pt3) this.c).h(ot3Var.a, ot3Var.b, (Exception) this.d);
                return;
            case 15:
                ot3 ot3Var2 = (ot3) this.b;
                ((pt3) this.c).N(ot3Var2.a, ot3Var2.b, (hl2) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((xx3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (u87) this.d);
                return;
            case 19:
                ry3 ry3Var = (ry3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = ry3Var.w;
                sy3 sy3Var = ry3Var.O;
                ArrayList arrayList10 = ry3Var.s;
                if (TextUtils.equals(str7, ry3Var.I)) {
                    ry3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    ry3Var.E.clear();
                    ry3Var.n.clear();
                    ry3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        ry3Var.y = tL_messages_stickers.stickers.size() + ry3Var.y;
                    }
                    ry3Var.J = ry3Var.I;
                    ry3Var.f();
                    iy3 iy3Var = sy3Var.b;
                    int i11 = iy3.q3;
                    iy3Var.G1(0, 0);
                    sy3Var.f.c(false);
                    sy3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                g43 g43Var = (g43) this.b;
                vqe vqeVar = (vqe) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    qq4 a = uoe.a(g43Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    pq4 pq4Var = (pq4) a.a;
                    synchronized (pq4Var.c) {
                        try {
                            pq4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new mz3(vqeVar, threadPoolExecutor));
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
                qd qdVar = (qd) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    qdVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        qd u0 = rj.u0(externalActionActivity, qf6.M0(2131743459, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new pf(externalActionActivity, tL_error, (byte) 9));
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
                    ve4.g(e7, true);
                    return;
                }
            case 23:
                pj7 pj7Var2 = (pj7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                qac qacVar = (qac) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = pj7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj4 = arrayList12.get(i12);
                            i12++;
                            arrayList14.add(Long.valueOf(((qa4) obj4).b));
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
                                        if (TLdeserialize.hash == ((qa4) arrayList12.get(i4)).b) {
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
                        ve4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    pl.e3(new d24(qacVar, arrayList13, (byte) 10));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                zd4 zd4Var = (zd4) this.b;
                int[] iArr = (int[]) this.c;
                qd4 qd4Var = (qd4) this.d;
                zd4Var.l = null;
                zd4Var.k = true;
                int i14 = iArr[0] - 1;
                iArr[0] = i14;
                if (i14 == 0) {
                    qd4Var.run();
                    return;
                }
                return;
            case 25:
                ae4 ae4Var = (ae4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (ae4Var.Y != 3 || ae4Var.z) {
                    fileArr[0] = ae4Var.J0;
                } else {
                    fileArr[0] = ae4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                qe4 qe4Var = (qe4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = bg4.I;
                } else {
                    Integer num = (Integer) bg4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                qe4Var.a0(document, null, null, null, null, obj5, null, 0L, b2, qe4.N, 0L, false, 0);
                return;
            case 27:
                qe4 qe4Var2 = (qe4) this.b;
                se4 se4Var = (se4) this.c;
                ae4 ae4Var2 = (ae4) this.d;
                if (((ArrayList) se4Var.d).remove(ae4Var2)) {
                    qe4Var2.w.remove(ae4Var2.r);
                    se4Var.b(ae4Var2.j);
                    return;
                }
                return;
            case 28:
                cf4 cf4Var = (cf4) this.b;
                File file = (File) this.c;
                bf4 bf4Var = (bf4) this.d;
                cf4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = cf4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, bf4Var.a);
                        sQLitePreparedStatement.bindInteger(3, bf4Var.b);
                        sQLitePreparedStatement.bindInteger(4, bf4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        ve4.g(e9, true);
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
                hi4 hi4Var = (hi4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                hi4Var.getClass();
                hi4.x0(tL_error2, hi4Var, c41.b0(hi4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ah7.e1().edit().putBoolean("n_0", true).apply();
                    hi4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    dh4 dh4Var = new dh4(hi4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    dh4Var.y = new hh4(hi4Var, b2);
                    dh4Var.x = new hh4(hi4Var, b);
                    hi4Var.presentFragment(dh4Var);
                    pl.f3(new d24(hi4Var, tL_chatlists_exportedChatlistInvite, (byte) 29), 200L);
                    return;
                }
                return;
        }
    }
}
