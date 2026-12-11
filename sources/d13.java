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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d13(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:0x060f  */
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
        byte b2 = 2;
        byte b3 = 3;
        b3 = 3;
        int i2 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                je1 je1Var = (je1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                b13 b13Var = (b13) je1Var.f;
                b13Var.getClass();
                try {
                    ((hl4) b13Var.d.d).H(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = b13Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                rtb rtbVar = (rtb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                ewb ewbVar = (ewb) this.d;
                rtbVar.setText(charSequence);
                hxb.X(rtbVar.getTextView(), jwb.B6, ewbVar);
                return;
            case 2:
                am3 am3Var = (am3) this.b;
                pj1 pj1Var = (pj1) this.c;
                e eVar = (e) this.d;
                am3Var.removeSelfFromStack();
                pj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                am3 am3Var2 = (am3) this.b;
                zl3 zl3Var = (zl3) this.c;
                int length = ((Object[]) this.d).length;
                am3Var2.P4(zl3Var);
                ol3 ol3Var = am3Var2.A0;
                if (ol3Var == null || ol3Var.getVisibility() != 0) {
                    return;
                }
                am3Var2.A0.d();
                return;
            case 4:
                rl3 rl3Var = (rl3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qh7 qh7Var = (qh7) this.d;
                boolean z = zArr[0];
                am3 am3Var3 = rl3Var.b;
                if (z) {
                    am3Var3.presentFragment(new uh4(qh7Var, null));
                    return;
                } else {
                    ki4.V0(am3Var3, qh7Var, null);
                    return;
                }
            case 5:
                rm3 rm3Var = (rm3) this.b;
                zk7 zk7Var = (zk7) this.c;
                qm3 qm3Var = (qm3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = zk7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                lf4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                am.f3(new tf7((Object) rm3Var, (Object) arrayList3, j, (Object) str, (Object) qm3Var, (byte) 6));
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
                    ArrayList k0 = zk7Var.k0(arrayList4);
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
                am.f3(new tf7((Object) rm3Var, (Object) arrayList3, j, (Object) str, (Object) qm3Var, (byte) 6));
                return;
            case 6:
                yn3 yn3Var = (yn3) this.b;
                HashSet hashSet = (HashSet) this.c;
                on3 on3Var = (on3) this.d;
                int i5 = yn3Var.t0;
                li7 s1 = li7.s1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.S : s1.R;
                    zk7 a0 = zk7.a0(i5);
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
                am.f3(on3Var);
                return;
            case 7:
                ((wn3) this.b).a((vn6) this.d, (ArrayList) this.c);
                return;
            case 8:
                io3 io3Var = (io3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                go3 go3Var = (go3) this.d;
                io3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                io3Var.b();
                go3Var.d(null, null);
                return;
            case 9:
                kp3 kp3Var = (kp3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                kp3Var.getClass();
                DictationAsr.p0(str4, str5);
                kp3Var.D(str4);
                return;
            case 10:
                kp3 kp3Var2 = (kp3) this.b;
                String str6 = (String) this.c;
                ho3 ho3Var = (ho3) this.d;
                if (kp3Var2.r == 4) {
                    kp3Var2.J(3);
                    kp3Var2.y(str6);
                    kp3Var2.w.e(ho3Var.a(), false);
                    kp3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                er3 er3Var = (er3) this.b;
                Runnable runnable = (Runnable) this.c;
                dr3 dr3Var = (dr3) this.d;
                er3Var.getClass();
                runnable.run();
                Utilities.e.b(new fg3(er3Var, dr3Var, (byte) 22));
                return;
            case 12:
                us3 us3Var = (us3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = us3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = us3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 13:
                vt3 vt3Var = (vt3) this.b;
                ((wt3) this.c).a(vt3Var.a, vt3Var.b, (Exception) this.d);
                return;
            case 14:
                vt3 vt3Var2 = (vt3) this.b;
                ((wt3) this.c).N(vt3Var2.a, vt3Var2.b, (pl2) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((ey3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (ca7) this.d);
                return;
            case 18:
                yy3 yy3Var = (yy3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = yy3Var.w;
                zy3 zy3Var = yy3Var.O;
                ArrayList arrayList10 = yy3Var.s;
                if (TextUtils.equals(str7, yy3Var.I)) {
                    yy3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    yy3Var.E.clear();
                    yy3Var.n.clear();
                    yy3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        yy3Var.y = tL_messages_stickers.stickers.size() + yy3Var.y;
                    }
                    yy3Var.J = yy3Var.I;
                    yy3Var.f();
                    py3 py3Var = zy3Var.b;
                    int i6 = py3.r3;
                    py3Var.G1(0, 0);
                    zy3Var.f.c(false);
                    zy3Var.e.n(false);
                    return;
                }
                return;
            case 19:
                ok0 ok0Var = (ok0) this.b;
                bte bteVar = (bte) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    er4 a = are.a(ok0Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    dr4 dr4Var = (dr4) a.a;
                    synchronized (dr4Var.c) {
                        try {
                            dr4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.c(new tz3(bteVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    bteVar.a(th6);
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
                ce ceVar = (ce) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    ceVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ce u0 = ck.u0(externalActionActivity, jh6.M0(2131743394, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new ag(externalActionActivity, tL_error, (byte) 9));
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
                    lf4.g(e6, true);
                    return;
                }
            case 22:
                zk7 zk7Var2 = (zk7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                xcc xccVar = (xcc) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = zk7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((wa4) obj3).b));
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
                                        if (TLdeserialize.hash == ((wa4) arrayList12.get(i2)).b) {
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
                        lf4.g(e7, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    am.f3(new g04(xccVar, arrayList13, (byte) 11));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                pe4 pe4Var = (pe4) this.b;
                int[] iArr = (int[]) this.c;
                ge4 ge4Var = (ge4) this.d;
                pe4Var.l = null;
                pe4Var.k = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    ge4Var.run();
                    return;
                }
                return;
            case 24:
                qe4 qe4Var = (qe4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (qe4Var.Y != 3 || qe4Var.z) {
                    fileArr[0] = qe4Var.J0;
                } else {
                    fileArr[0] = qe4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 25:
                gf4 gf4Var = (gf4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = rg4.I;
                } else {
                    Integer num = (Integer) rg4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b3 = num.intValue();
                    }
                }
                gf4Var.a0(document, null, null, null, null, obj4, null, 0L, b3, gf4.N, 0L, false, 0);
                return;
            case 26:
                gf4 gf4Var2 = (gf4) this.b;
                if4 if4Var = (if4) this.c;
                qe4 qe4Var2 = (qe4) this.d;
                if (((ArrayList) if4Var.d).remove(qe4Var2)) {
                    gf4Var2.w.remove(qe4Var2.r);
                    if4Var.b(qe4Var2.j);
                    return;
                }
                return;
            case 27:
                sf4 sf4Var = (sf4) this.b;
                File file = (File) this.c;
                rf4 rf4Var = (rf4) this.d;
                sf4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = sf4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, rf4Var.a);
                        sQLitePreparedStatement.bindInteger(3, rf4Var.b);
                        sQLitePreparedStatement.bindInteger(4, rf4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e8) {
                        lf4.g(e8, true);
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
            case 28:
                yi4 yi4Var = (yi4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                yi4Var.getClass();
                yi4.y0(tL_error2, yi4Var, m41.b0(yi4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    li7.e1().edit().putBoolean("n_0", true).apply();
                    yi4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    uh4 uh4Var = new uh4(yi4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    uh4Var.y = new yh4(yi4Var, b3);
                    uh4Var.x = new yh4(yi4Var, b);
                    yi4Var.presentFragment(uh4Var);
                    am.g3(new ci4(yi4Var, tL_chatlists_exportedChatlistInvite, b2), 200L);
                    return;
                }
                return;
            default:
                ki4 ki4Var = (ki4) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar2 = ki4Var.n1;
                yi4.y0(tL_error3, eVar2, new m41(ki4Var.R1, null));
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    li7.e1().edit().putBoolean("n_0", true).apply();
                    ki4Var.dismiss();
                    eVar2.getMessagesController().k3(true, null);
                    eVar2.presentFragment(new uh4(ki4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject3).invite));
                    return;
                }
                return;
        }
    }
}
