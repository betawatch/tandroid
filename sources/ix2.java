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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ix2(Object obj, Object obj2, Object obj3, byte b) {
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
        byte b2 = 3;
        b2 = 3;
        int i4 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r8 = null;
        SQLiteCursor sQLiteCursor4 = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                nx2 nx2Var = (nx2) this.b;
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
                            TLRPC.User X1 = nx2Var.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X1 != null) {
                                X1.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList.add(tL_user);
                        }
                    }
                    i = 1;
                    nx2Var.getMessagesStorage().n2(arrayList, true);
                }
                yt7 notificationCenter = nx2Var.getNotificationCenter();
                int i6 = qh7.w5;
                Object[] objArr = new Object[i];
                objArr[0] = 4;
                notificationCenter.k(2, objArr);
                return;
            case 1:
                fe1 fe1Var = (fe1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                z03 z03Var = (z03) fe1Var.f;
                z03Var.getClass();
                try {
                    ((dl4) z03Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = z03Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                atb atbVar = (atb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                nvb nvbVar = (nvb) this.d;
                atbVar.setText(charSequence);
                qwb.X(atbVar.getTextView(), svb.B6, nvbVar);
                return;
            case 3:
                xl3 xl3Var = (xl3) this.b;
                nj1 nj1Var = (nj1) this.c;
                e eVar = (e) this.d;
                xl3Var.removeSelfFromStack();
                nj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 4:
                xl3 xl3Var2 = (xl3) this.b;
                wl3 wl3Var = (wl3) this.c;
                int length = ((Object[]) this.d).length;
                xl3Var2.O4(wl3Var);
                ll3 ll3Var = xl3Var2.A0;
                if (ll3Var == null || ll3Var.getVisibility() != 0) {
                    return;
                }
                xl3Var2.A0.d();
                return;
            case 5:
                ol3 ol3Var = (ol3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                wg7 wg7Var = (wg7) this.d;
                boolean z2 = zArr[0];
                xl3 xl3Var3 = ol3Var.b;
                if (z2) {
                    xl3Var3.presentFragment(new rh4(wg7Var, null));
                    return;
                } else {
                    ii4.V0(xl3Var3, wg7Var, null);
                    return;
                }
            case 6:
                om3 om3Var = (om3) this.b;
                gk7 gk7Var = (gk7) this.c;
                nm3 nm3Var = (nm3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = gk7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                        if4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        ul.e3(new af7((Object) om3Var, (Object) arrayList3, j, (Object) str, (Object) nm3Var, (byte) 6));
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
                    ArrayList k0 = gk7Var.k0(arrayList4);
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
                ul.e3(new af7((Object) om3Var, (Object) arrayList3, j, (Object) str, (Object) nm3Var, (byte) 6));
                return;
            case 7:
                wn3 wn3Var = (wn3) this.b;
                HashSet hashSet = (HashSet) this.c;
                mn3 mn3Var = (mn3) this.d;
                int i10 = wn3Var.t0;
                qh7 s1 = qh7.s1(i10);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.S : s1.R;
                    gk7 a0 = gk7.a0(i10);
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
                ul.e3(mn3Var);
                return;
            case 8:
                ((un3) this.b).a((qm6) this.d, (ArrayList) this.c);
                return;
            case 9:
                go3 go3Var = (go3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                eo3 eo3Var = (eo3) this.d;
                go3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                go3Var.b();
                eo3Var.d(null, null);
                return;
            case 10:
                ip3 ip3Var = (ip3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                ip3Var.getClass();
                DictationAsr.p0(str4, str5);
                ip3Var.D(str4);
                return;
            case 11:
                ip3 ip3Var2 = (ip3) this.b;
                String str6 = (String) this.c;
                fo3 fo3Var = (fo3) this.d;
                if (ip3Var2.r == 4) {
                    ip3Var2.J(3);
                    ip3Var2.y(str6);
                    ip3Var2.w.e(fo3Var.a(), false);
                    ip3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 12:
                cr3 cr3Var = (cr3) this.b;
                Runnable runnable = (Runnable) this.c;
                br3 br3Var = (br3) this.d;
                cr3Var.getClass();
                runnable.run();
                Utilities.e.b(new aj3(cr3Var, br3Var, (byte) 21));
                return;
            case 13:
                ss3 ss3Var = (ss3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = ss3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = ss3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 14:
                tt3 tt3Var = (tt3) this.b;
                ((ut3) this.c).a(tt3Var.a, tt3Var.b, (Exception) this.d);
                return;
            case 15:
                tt3 tt3Var2 = (tt3) this.b;
                ((ut3) this.c).N(tt3Var2.a, tt3Var2.b, (ll2) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 17:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 18:
                ((cy3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (k97) this.d);
                return;
            case 19:
                wy3 wy3Var = (wy3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = wy3Var.w;
                xy3 xy3Var = wy3Var.O;
                ArrayList arrayList10 = wy3Var.s;
                if (TextUtils.equals(str7, wy3Var.I)) {
                    wy3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    wy3Var.E.clear();
                    wy3Var.n.clear();
                    wy3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        wy3Var.y = tL_messages_stickers.stickers.size() + wy3Var.y;
                    }
                    wy3Var.J = wy3Var.I;
                    wy3Var.f();
                    ny3 ny3Var = xy3Var.b;
                    int i11 = ny3.r3;
                    ny3Var.G1(0, 0);
                    xy3Var.f.c(false);
                    xy3Var.e.n(false);
                    return;
                }
                return;
            case 20:
                ik0 ik0Var = (ik0) this.b;
                qse qseVar = (qse) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    ar4 a = pqe.a(ik0Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    zq4 zq4Var = (zq4) a.a;
                    synchronized (zq4Var.c) {
                        try {
                            zq4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new rz3(qseVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    qseVar.a(th6);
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
                wd wdVar = (wd) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    wdVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        wd u0 = xj.u0(externalActionActivity, fg6.M0(2131743417, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new vf(externalActionActivity, tL_error, (byte) 9));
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
                    if4.g(e7, true);
                    return;
                }
            case 23:
                gk7 gk7Var2 = (gk7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                jcc jccVar = (jcc) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = gk7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size4 = arrayList12.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj4 = arrayList12.get(i12);
                            i12++;
                            arrayList14.add(Long.valueOf(((ta4) obj4).b));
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
                                        if (TLdeserialize.hash == ((ta4) arrayList12.get(i4)).b) {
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
                        if4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    ul.e3(new h24(jccVar, arrayList13, (byte) 10));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 24:
                me4 me4Var = (me4) this.b;
                int[] iArr = (int[]) this.c;
                de4 de4Var = (de4) this.d;
                me4Var.l = null;
                me4Var.k = true;
                int i14 = iArr[0] - 1;
                iArr[0] = i14;
                if (i14 == 0) {
                    de4Var.run();
                    return;
                }
                return;
            case 25:
                ne4 ne4Var = (ne4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (ne4Var.Y != 3 || ne4Var.z) {
                    fileArr[0] = ne4Var.J0;
                } else {
                    fileArr[0] = ne4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                df4 df4Var = (df4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj5 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = og4.I;
                } else {
                    Integer num = (Integer) og4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                df4Var.a0(document, null, null, null, null, obj5, null, 0L, b2, df4.N, 0L, false, 0);
                return;
            case 27:
                df4 df4Var2 = (df4) this.b;
                ff4 ff4Var = (ff4) this.c;
                ne4 ne4Var2 = (ne4) this.d;
                if (((ArrayList) ff4Var.d).remove(ne4Var2)) {
                    df4Var2.w.remove(ne4Var2.r);
                    ff4Var.b(ne4Var2.j);
                    return;
                }
                return;
            case 28:
                pf4 pf4Var = (pf4) this.b;
                File file = (File) this.c;
                of4 of4Var = (of4) this.d;
                pf4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = pf4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, of4Var.a);
                        sQLitePreparedStatement.bindInteger(3, of4Var.b);
                        sQLitePreparedStatement.bindInteger(4, of4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        if4.g(e9, true);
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
                vi4 vi4Var = (vi4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                vi4Var.getClass();
                vi4.x0(tL_error2, vi4Var, h41.b0(vi4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    qh7.e1().edit().putBoolean("n_0", true).apply();
                    vi4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    rh4 rh4Var = new rh4(vi4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    rh4Var.y = new vh4(vi4Var, b2);
                    rh4Var.x = new vh4(vi4Var, b);
                    vi4Var.presentFragment(rh4Var);
                    ul.f3(new zh4(vi4Var, tL_chatlists_exportedChatlistInvite, b3), 200L);
                    return;
                }
                return;
        }
    }
}
