// default package

import android.content.Intent;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g33(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0634  */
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
        byte b = 9;
        byte b2 = 4;
        byte b3 = 3;
        b3 = 3;
        int i2 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r10 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                mvb mvbVar = (mvb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                yxb yxbVar = (yxb) this.d;
                mvbVar.setText(charSequence);
                ezb.X(mvbVar.getTextView(), cyb.v6, yxbVar);
                return;
            case 1:
                om3 om3Var = (om3) this.b;
                sj1 sj1Var = (sj1) this.c;
                e eVar = (e) this.d;
                om3Var.removeSelfFromStack();
                sj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 2:
                om3 om3Var2 = (om3) this.b;
                nm3 nm3Var = (nm3) this.c;
                int length = ((Object[]) this.d).length;
                om3Var2.P4(nm3Var);
                cm3 cm3Var = om3Var2.A0;
                if (cm3Var == null || cm3Var.getVisibility() != 0) {
                    return;
                }
                om3Var2.A0.d();
                return;
            case 3:
                fm3 fm3Var = (fm3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qi7 qi7Var = (qi7) this.d;
                boolean z = zArr[0];
                om3 om3Var3 = fm3Var.b;
                if (z) {
                    om3Var3.presentFragment(new ji4(qi7Var, null));
                    return;
                } else {
                    zi4.V0(om3Var3, qi7Var, null);
                    return;
                }
            case 4:
                en3 en3Var = (en3) this.b;
                zl7 zl7Var = (zl7) this.c;
                dn3 dn3Var = (dn3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = zl7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            arrayList4.add(Long.valueOf(queryFinalized.longValue(0)));
                            j = Math.max(j, queryFinalized.longValue(1));
                            str = queryFinalized.stringValue(2);
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            try {
                                bg4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                bm.f3(new tg7((Object) en3Var, (Object) arrayList3, j, (Object) str, (Object) dn3Var, (byte) 6));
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
                    ArrayList k0 = zl7Var.k0(arrayList4);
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
                        i2 = i4 == true ? 1 : 0;
                        k0 = arrayList2;
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    str = null;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                bm.f3(new tg7((Object) en3Var, (Object) arrayList3, j, (Object) str, (Object) dn3Var, (byte) 6));
                return;
            case 5:
                lo3 lo3Var = (lo3) this.b;
                HashSet hashSet = (HashSet) this.c;
                bo3 bo3Var = (bo3) this.d;
                int i5 = lo3Var.t0;
                lj7 s1 = lj7.s1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.S : s1.R;
                    zl7 a0 = zl7.a0(i5);
                    try {
                        sQLiteDatabase = a0.b;
                    } catch (Exception e3) {
                        e = e3;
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
                        } catch (Exception e4) {
                            e = e4;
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
                bm.f3(bo3Var);
                return;
            case 6:
                ((jo3) this.b).a((to6) this.d, (ArrayList) this.c);
                return;
            case 7:
                vo3 vo3Var = (vo3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                to3 to3Var = (to3) this.d;
                vo3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                vo3Var.b();
                to3Var.c(null, null);
                return;
            case 8:
                zp3 zp3Var = (zp3) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                zp3Var.getClass();
                DictationAsr.t0(str2, str3);
                zp3Var.D(str2);
                return;
            case 9:
                zp3 zp3Var2 = (zp3) this.b;
                String str4 = (String) this.c;
                uo3 uo3Var = (uo3) this.d;
                if (zp3Var2.r == 4) {
                    zp3Var2.J(3);
                    zp3Var2.y(str4);
                    zp3Var2.w.e(uo3Var.a(), false);
                    zp3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 10:
                ur3 ur3Var = (ur3) this.b;
                Runnable runnable = (Runnable) this.c;
                tr3 tr3Var = (tr3) this.d;
                ur3Var.getClass();
                runnable.run();
                Utilities.e.b(new vj3(ur3Var, tr3Var, (byte) 20));
                return;
            case 11:
                kt3 kt3Var = (kt3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = kt3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = kt3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 12:
                lu3 lu3Var = (lu3) this.b;
                ((mu3) this.c).a(lu3Var.a, lu3Var.b, (Exception) this.d);
                return;
            case 13:
                lu3 lu3Var2 = (lu3) this.b;
                ((mu3) this.c).N(lu3Var2.a, lu3Var2.b, (bm2) this.d);
                return;
            case 14:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 16:
                ((uy3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (ab7) this.d);
                return;
            case 17:
                oz3 oz3Var = (oz3) this.b;
                String str5 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = oz3Var.w;
                pz3 pz3Var = oz3Var.O;
                ArrayList arrayList10 = oz3Var.s;
                if (TextUtils.equals(str5, oz3Var.I)) {
                    oz3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    oz3Var.E.clear();
                    oz3Var.n.clear();
                    oz3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        oz3Var.y = tL_messages_stickers.stickers.size() + oz3Var.y;
                    }
                    oz3Var.J = oz3Var.I;
                    oz3Var.f();
                    fz3 fz3Var = pz3Var.b;
                    int i6 = fz3.r3;
                    fz3Var.G1(0, 0);
                    pz3Var.f.c(false);
                    pz3Var.e.n(false);
                    return;
                }
                return;
            case 18:
                b53 b53Var = (b53) this.b;
                fve fveVar = (fve) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    tr4 a = hte.a(b53Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    sr4 sr4Var = (sr4) a.a;
                    synchronized (sr4Var.c) {
                        try {
                            sr4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new j04(fveVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    fveVar.a(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 19:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    firebaseMessagingService.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                de deVar = (de) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    deVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        de u0 = dk.u0(externalActionActivity, hi6.M0(2131743378, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new bg(externalActionActivity, tL_error, b));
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
                } catch (Exception e5) {
                    bg4.g(e5, true);
                    return;
                }
            case 21:
                zl7 zl7Var2 = (zl7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                xec xecVar = (xec) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = zl7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((mb4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i8 = -1;
                                    for (int i9 = 0; i9 < arrayList12.size(); i9++) {
                                        if (TLdeserialize.hash == ((mb4) arrayList12.get(i9)).b) {
                                            i8 = i9;
                                        }
                                    }
                                    if (i8 >= 0 && i8 < arrayList13.size()) {
                                        arrayList13.set(i8, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Throwable th7) {
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                        throw th7;
                    }
                } catch (Exception e6) {
                    bg4.g(e6, true);
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                }
                bm.f3(new z24(xecVar, arrayList13, b));
                return;
            case 22:
                ff4 ff4Var = (ff4) this.b;
                int[] iArr = (int[]) this.c;
                we4 we4Var = (we4) this.d;
                ff4Var.l = null;
                ff4Var.k = true;
                int i10 = iArr[0] - 1;
                iArr[0] = i10;
                if (i10 == 0) {
                    we4Var.run();
                    return;
                }
                return;
            case 23:
                gf4 gf4Var = (gf4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (gf4Var.Y != 3 || gf4Var.z) {
                    fileArr[0] = gf4Var.J0;
                } else {
                    fileArr[0] = gf4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 24:
                wf4 wf4Var = (wf4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = hh4.I;
                } else {
                    Integer num = (Integer) hh4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b3 = num.intValue();
                    }
                }
                wf4Var.a0(document, null, null, null, null, obj4, null, 0L, b3, wf4.N, 0L, false, 0);
                return;
            case 25:
                wf4 wf4Var2 = (wf4) this.b;
                yf4 yf4Var = (yf4) this.c;
                gf4 gf4Var2 = (gf4) this.d;
                if (((ArrayList) yf4Var.d).remove(gf4Var2)) {
                    wf4Var2.w.remove(gf4Var2.r);
                    yf4Var.b(gf4Var2.j);
                    return;
                }
                return;
            case 26:
                ig4 ig4Var = (ig4) this.b;
                File file = (File) this.c;
                hg4 hg4Var = (hg4) this.d;
                ig4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = ig4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, hg4Var.a);
                        sQLitePreparedStatement.bindInteger(3, hg4Var.b);
                        sQLitePreparedStatement.bindInteger(4, hg4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th8;
                    }
                } catch (Exception e7) {
                    bg4.g(e7, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 27:
                mj4 mj4Var = (mj4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                mj4Var.getClass();
                mj4.y0(tL_error2, mj4Var, m41.b0(mj4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    lj7.e1().edit().putBoolean("n_0", true).apply();
                    mj4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    ji4 ji4Var = new ji4(mj4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    ji4Var.y = new ni4(mj4Var, b3);
                    ji4Var.x = new ni4(mj4Var, b2);
                    mj4Var.presentFragment(ji4Var);
                    bm.g3(new ri4(mj4Var, tL_chatlists_exportedChatlistInvite, 0 == true ? (byte) 1 : (byte) 0), 200L);
                    return;
                }
                return;
            case 28:
                zi4 zi4Var = (zi4) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar2 = zi4Var.n1;
                mj4.y0(tL_error3, eVar2, new m41(zi4Var.R1, null));
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    lj7.e1().edit().putBoolean("n_0", true).apply();
                    zi4Var.dismiss();
                    eVar2.getMessagesController().k3(true, null);
                    eVar2.presentFragment(new ji4(zi4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject3).invite));
                    return;
                }
                return;
            default:
                gj4 gj4Var = (gj4) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                ej4 ej4Var = (ej4) this.d;
                if (tL_error4 != null) {
                    m41.b0(gj4Var.a).t(hi6.M0(2131743437, null), null).j();
                    bm.r(ej4Var);
                    return;
                }
                return;
        }
    }
}
