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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nx2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05c6  */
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
        byte b2 = 2;
        byte b3 = 3;
        b3 = 3;
        int i4 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r8 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                sx2 sx2Var = (sx2) this.b;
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
                            TLRPC.User X1 = sx2Var.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList.add(tL_user);
                        }
                    }
                    i = 1;
                    sx2Var.getMessagesStorage().n2(arrayList, true);
                }
                dv7 notificationCenter = sx2Var.getNotificationCenter();
                int i6 = xi7.w5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                ke1 ke1Var = (ke1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                e13 e13Var = (e13) ke1Var.f;
                e13Var.getClass();
                try {
                    ((hl4) e13Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = e13Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                wtb wtbVar = (wtb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                iwb iwbVar = (iwb) this.d;
                wtbVar.setText(charSequence);
                lxb.X(wtbVar.getTextView(), nwb.B6, iwbVar);
                return;
            case 3:
                bm3 bm3Var = (bm3) this.b;
                rj1 rj1Var = (rj1) this.c;
                e eVar = (e) this.d;
                bm3Var.removeSelfFromStack();
                rj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                bm3 bm3Var2 = (bm3) this.b;
                am3 am3Var = (am3) this.c;
                int length = ((Object[]) this.d).length;
                bm3Var2.O4(am3Var);
                pl3 pl3Var = bm3Var2.A0;
                if (pl3Var == null || pl3Var.getVisibility() != 0) {
                    return;
                }
                bm3Var2.A0.d();
                return;
            case 5:
                sl3 sl3Var = (sl3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                di7 di7Var = (di7) this.d;
                boolean z2 = zArr[0];
                bm3 bm3Var3 = sl3Var.b;
                if (z2) {
                    bm3Var3.presentFragment(new vh4(di7Var, null));
                    return;
                } else {
                    mi4.V0(bm3Var3, di7Var, null);
                    return;
                }
            case 6:
                sm3 sm3Var = (sm3) this.b;
                ml7 ml7Var = (ml7) this.c;
                rm3 rm3Var = (rm3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = ml7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        mf4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        bm.f3(new gg7((Object) sm3Var, (Object) arrayList3, j, (Object) str, (Object) rm3Var, (byte) 6));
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
                    ArrayList k0 = ml7Var.k0(arrayList4);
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
                bm.f3(new gg7((Object) sm3Var, (Object) arrayList3, j, (Object) str, (Object) rm3Var, (byte) 6));
                return;
            case 7:
                zn3 zn3Var = (zn3) this.b;
                HashSet hashSet = (HashSet) this.c;
                pn3 pn3Var = (pn3) this.d;
                int i10 = zn3Var.t0;
                xi7 s1 = xi7.s1(i10);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.S : s1.R;
                    ml7 a0 = ml7.a0(i10);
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
                bm.f3(pn3Var);
                return;
            case 8:
                ((xn3) this.b).a((wn6) this.d, (ArrayList) this.c);
                return;
            case 9:
                jo3 jo3Var = (jo3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                ho3 ho3Var = (ho3) this.d;
                jo3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                jo3Var.b();
                ho3Var.d(null, null);
                return;
            case 10:
                lp3 lp3Var = (lp3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                lp3Var.getClass();
                DictationAsr.p0(str4, str5);
                lp3Var.D(str4);
                return;
            case 11:
                lp3 lp3Var2 = (lp3) this.b;
                String str6 = (String) this.c;
                io3 io3Var = (io3) this.d;
                if (lp3Var2.r == 4) {
                    lp3Var2.J(3);
                    lp3Var2.y(str6);
                    lp3Var2.w.e(io3Var.a(), false);
                    lp3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                fr3 fr3Var = (fr3) this.b;
                Runnable runnable = (Runnable) this.c;
                er3 er3Var = (er3) this.d;
                fr3Var.getClass();
                runnable.run();
                Utilities.e.b(new gg3(fr3Var, er3Var, (byte) 22));
                return;
            case 13:
                ws3 ws3Var = (ws3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = ws3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = ws3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                xt3 xt3Var = (xt3) this.b;
                ((yt3) this.c).a(xt3Var.a, xt3Var.b, (Exception) this.d);
                return;
            case 15:
                xt3 xt3Var2 = (xt3) this.b;
                ((yt3) this.c).N(xt3Var2.a, xt3Var2.b, (pl2) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((hy3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (pa7) this.d);
                return;
            case 19:
                az3 az3Var = (az3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = az3Var.w;
                bz3 bz3Var = az3Var.O;
                ArrayList arrayList10 = az3Var.s;
                if (TextUtils.equals(str7, az3Var.I)) {
                    az3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    az3Var.E.clear();
                    az3Var.n.clear();
                    az3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        az3Var.y = tL_messages_stickers.stickers.size() + az3Var.y;
                    }
                    az3Var.J = az3Var.I;
                    az3Var.f();
                    ry3 ry3Var = bz3Var.b;
                    int i11 = ry3.r3;
                    ry3Var.G1(0, 0);
                    bz3Var.f.c(false);
                    bz3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                nk0 nk0Var = (nk0) this.b;
                jte jteVar = (jte) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    gr4 a = ire.a(nk0Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    fr4 fr4Var = (fr4) a.a;
                    synchronized (fr4Var.c) {
                        try {
                            fr4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.c(new vz3(jteVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    jteVar.a(th6);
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
                de deVar = (de) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    deVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        de u0 = dk.u0(externalActionActivity, kh6.M0(2131743408, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new bg(externalActionActivity, tL_error, (byte) 9));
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
                    mf4.g(e7, true);
                    return;
                }
            case 23:
                ml7 ml7Var2 = (ml7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ddc ddcVar = (ddc) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = ml7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj4 = arrayList12.get(i12);
                            i12++;
                            arrayList14.add(Long.valueOf(((xa4) obj4).b));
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
                                        if (TLdeserialize.hash == ((xa4) arrayList12.get(i4)).b) {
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
                        mf4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    bm.f3(new i04(ddcVar, arrayList13, (byte) 11));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                qe4 qe4Var = (qe4) this.b;
                int[] iArr = (int[]) this.c;
                he4 he4Var = (he4) this.d;
                qe4Var.l = null;
                qe4Var.k = true;
                int i14 = iArr[0] - 1;
                iArr[0] = i14;
                if (i14 == 0) {
                    he4Var.run();
                    return;
                }
                return;
            case 25:
                re4 re4Var = (re4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (re4Var.Y != 3 || re4Var.z) {
                    fileArr[0] = re4Var.J0;
                } else {
                    fileArr[0] = re4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                hf4 hf4Var = (hf4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = sg4.I;
                } else {
                    Integer num = (Integer) sg4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b3 = num.intValue();
                    }
                }
                hf4Var.a0(document, null, null, null, null, obj5, null, 0L, b3, hf4.N, 0L, false, 0);
                return;
            case 27:
                hf4 hf4Var2 = (hf4) this.b;
                jf4 jf4Var = (jf4) this.c;
                re4 re4Var2 = (re4) this.d;
                if (((ArrayList) jf4Var.d).remove(re4Var2)) {
                    hf4Var2.w.remove(re4Var2.r);
                    jf4Var.b(re4Var2.j);
                    return;
                }
                return;
            case 28:
                tf4 tf4Var = (tf4) this.b;
                File file = (File) this.c;
                sf4 sf4Var = (sf4) this.d;
                tf4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = tf4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, sf4Var.a);
                        sQLitePreparedStatement.bindInteger(3, sf4Var.b);
                        sQLitePreparedStatement.bindInteger(4, sf4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        mf4.g(e9, true);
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
                zi4 zi4Var = (zi4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                zi4Var.getClass();
                zi4.x0(tL_error2, zi4Var, m41.b0(zi4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    xi7.e1().edit().putBoolean("n_0", true).apply();
                    zi4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    vh4 vh4Var = new vh4(zi4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    vh4Var.y = new zh4(zi4Var, b3);
                    vh4Var.x = new zh4(zi4Var, b);
                    zi4Var.presentFragment(vh4Var);
                    bm.g3(new di4(zi4Var, tL_chatlists_exportedChatlistInvite, b2), 200L);
                    return;
                }
                return;
        }
    }
}
