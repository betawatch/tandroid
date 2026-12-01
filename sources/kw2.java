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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kw2(Object obj, Object obj2, Object obj3, byte b) {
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
                pw2 pw2Var = (pw2) this.b;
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
                            TLRPC.User X1 = pw2Var.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList.add(tL_user);
                        }
                    }
                    i = 1;
                    pw2Var.getMessagesStorage().m2(arrayList, true);
                }
                nr7 notificationCenter = pw2Var.getNotificationCenter();
                int i6 = fg7.s5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                nd1 nd1Var = (nd1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                b03 b03Var = (b03) nd1Var.f;
                b03Var.getClass();
                try {
                    ((wj4) b03Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = b03Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                lqb lqbVar = (lqb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                ysb ysbVar = (ysb) this.d;
                lqbVar.setText(charSequence);
                aub.X(lqbVar.getTextView(), ctb.B6, ysbVar);
                return;
            case 3:
                yk3 yk3Var = (yk3) this.b;
                ui1 ui1Var = (ui1) this.c;
                e eVar = (e) this.d;
                yk3Var.removeSelfFromStack();
                ui1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                yk3 yk3Var2 = (yk3) this.b;
                xk3 xk3Var = (xk3) this.c;
                int length = ((Object[]) this.d).length;
                yk3Var2.N4(xk3Var);
                mk3 mk3Var = yk3Var2.A0;
                if (mk3Var == null || mk3Var.getVisibility() != 0) {
                    return;
                }
                yk3Var2.A0.d();
                return;
            case 5:
                pk3 pk3Var = (pk3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                lf7 lf7Var = (lf7) this.d;
                boolean z2 = zArr[0];
                yk3 yk3Var3 = pk3Var.b;
                if (z2) {
                    yk3Var3.presentFragment(new ig4(lf7Var, null));
                    return;
                } else {
                    yg4.V0(yk3Var3, lf7Var, null);
                    return;
                }
            case 6:
                pl3 pl3Var = (pl3) this.b;
                vi7 vi7Var = (vi7) this.c;
                ol3 ol3Var = (ol3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = vi7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        ae4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        gl.d3(new od7((Object) pl3Var, (Object) arrayList3, j, (Object) str, (Object) ol3Var, (byte) 6));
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
                    ArrayList k0 = vi7Var.k0(arrayList4);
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
                gl.d3(new od7((Object) pl3Var, (Object) arrayList3, j, (Object) str, (Object) ol3Var, (byte) 6));
                return;
            case 7:
                ym3 ym3Var = (ym3) this.b;
                HashSet hashSet = (HashSet) this.c;
                nm3 nm3Var = (nm3) this.d;
                int i10 = ym3Var.t0;
                fg7 s1 = fg7.s1(i10);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.Q : s1.P;
                    vi7 a0 = vi7.a0(i10);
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
                gl.d3(nm3Var);
                return;
            case 8:
                ((wm3) this.b).a((gl6) this.d, (ArrayList) this.c);
                return;
            case 9:
                in3 in3Var = (in3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                gn3 gn3Var = (gn3) this.d;
                in3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                in3Var.b();
                gn3Var.c(null, null);
                return;
            case 10:
                io3 io3Var = (io3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                io3Var.getClass();
                DictationAsr.e0(str4, str5);
                io3Var.D(str4);
                return;
            case 11:
                io3 io3Var2 = (io3) this.b;
                String str6 = (String) this.c;
                hn3 hn3Var = (hn3) this.d;
                if (io3Var2.r == 4) {
                    io3Var2.J(3);
                    io3Var2.y(str6);
                    io3Var2.w.e(hn3Var.a(), false);
                    io3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                cq3 cq3Var = (cq3) this.b;
                Runnable runnable = (Runnable) this.c;
                bq3 bq3Var = (bq3) this.d;
                cq3Var.getClass();
                runnable.run();
                Utilities.e.c(new bi3(cq3Var, bq3Var, (byte) 21));
                return;
            case 13:
                tr3 tr3Var = (tr3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = tr3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = tr3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                us3 us3Var = (us3) this.b;
                ((vs3) this.c).h(us3Var.a, us3Var.b, (Exception) this.d);
                return;
            case 15:
                us3 us3Var2 = (us3) this.b;
                ((vs3) this.c).N(us3Var2.a, us3Var2.b, (tk2) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((dx3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (a87) this.d);
                return;
            case 19:
                xx3 xx3Var = (xx3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = xx3Var.w;
                yx3 yx3Var = xx3Var.O;
                ArrayList arrayList10 = xx3Var.s;
                if (TextUtils.equals(str7, xx3Var.I)) {
                    xx3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    xx3Var.E.clear();
                    xx3Var.n.clear();
                    xx3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        xx3Var.y = tL_messages_stickers.stickers.size() + xx3Var.y;
                    }
                    xx3Var.J = xx3Var.I;
                    xx3Var.f();
                    nx3 nx3Var = yx3Var.b;
                    int i11 = nx3.q3;
                    nx3Var.F1(0, 0);
                    yx3Var.f.c(false);
                    yx3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                m33 m33Var = (m33) this.b;
                wpe wpeVar = (wpe) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    wp4 a = vne.a(m33Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    vp4 vp4Var = (vp4) a.a;
                    synchronized (vp4Var.c) {
                        try {
                            vp4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new sy3(wpeVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    wpeVar.a(th6);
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
                hd hdVar = (hd) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    hdVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        hd u0 = ij.u0(externalActionActivity, ve6.M0(2131743467, null), true);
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
                    ae4.g(e7, true);
                    return;
                }
            case 23:
                vi7 vi7Var2 = (vi7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                u9c u9cVar = (u9c) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = vi7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj4 = arrayList12.get(i12);
                            i12++;
                            arrayList14.add(Long.valueOf(((w94) obj4).b));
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
                                        if (TLdeserialize.hash == ((w94) arrayList12.get(i4)).b) {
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
                        ae4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    gl.d3(new i14(u9cVar, arrayList13, (byte) 10));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                ed4 ed4Var = (ed4) this.b;
                int[] iArr = (int[]) this.c;
                vc4 vc4Var = (vc4) this.d;
                ed4Var.l = null;
                ed4Var.k = true;
                int i14 = iArr[0] - 1;
                iArr[0] = i14;
                if (i14 == 0) {
                    vc4Var.run();
                    return;
                }
                return;
            case 25:
                fd4 fd4Var = (fd4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (fd4Var.Y != 3 || fd4Var.z) {
                    fileArr[0] = fd4Var.J0;
                } else {
                    fileArr[0] = fd4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                vd4 vd4Var = (vd4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = ff4.I;
                } else {
                    Integer num = (Integer) ff4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                vd4Var.a0(document, null, null, null, null, obj5, null, 0L, b2, vd4.N, 0L, false, 0);
                return;
            case 27:
                vd4 vd4Var2 = (vd4) this.b;
                xd4 xd4Var = (xd4) this.c;
                fd4 fd4Var2 = (fd4) this.d;
                if (((ArrayList) xd4Var.d).remove(fd4Var2)) {
                    vd4Var2.w.remove(fd4Var2.r);
                    xd4Var.b(fd4Var2.j);
                    return;
                }
                return;
            case 28:
                ge4 ge4Var = (ge4) this.b;
                File file = (File) this.c;
                fe4 fe4Var = (fe4) this.d;
                ge4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = ge4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, fe4Var.a);
                        sQLitePreparedStatement.bindInteger(3, fe4Var.b);
                        sQLitePreparedStatement.bindInteger(4, fe4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        ae4.g(e9, true);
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
                mh4 mh4Var = (mh4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                mh4Var.getClass();
                mh4.w0(tL_error2, mh4Var, p31.b0(mh4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    fg7.e1().edit().putBoolean("n_0", true).apply();
                    mh4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    ig4 ig4Var = new ig4(mh4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    ig4Var.y = new mg4(mh4Var, b2);
                    ig4Var.x = new mg4(mh4Var, b);
                    mh4Var.presentFragment(ig4Var);
                    gl.e3(new i14(mh4Var, tL_chatlists_exportedChatlistInvite, (byte) 29), 200L);
                    return;
                }
                return;
        }
    }
}
