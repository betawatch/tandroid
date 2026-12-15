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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ovb ovbVar = (ovb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                ayb aybVar = (ayb) this.d;
                ovbVar.setText(charSequence);
                gzb.X(ovbVar.getTextView(), eyb.v6, aybVar);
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
                ri7 ri7Var = (ri7) this.d;
                boolean z = zArr[0];
                om3 om3Var3 = fm3Var.b;
                if (z) {
                    om3Var3.presentFragment(new ki4(ri7Var, null));
                    return;
                } else {
                    aj4.V0(om3Var3, ri7Var, null);
                    return;
                }
            case 4:
                en3 en3Var = (en3) this.b;
                am7 am7Var = (am7) this.c;
                dn3 dn3Var = (dn3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = am7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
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
                                cg4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                bm.f3(new ug7((Object) en3Var, (Object) arrayList3, j, (Object) str, (Object) dn3Var, (byte) 6));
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
                    ArrayList k0 = am7Var.k0(arrayList4);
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
                bm.f3(new ug7((Object) en3Var, (Object) arrayList3, j, (Object) str, (Object) dn3Var, (byte) 6));
                return;
            case 5:
                lo3 lo3Var = (lo3) this.b;
                HashSet hashSet = (HashSet) this.c;
                bo3 bo3Var = (bo3) this.d;
                int i5 = lo3Var.t0;
                mj7 s1 = mj7.s1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.S : s1.R;
                    am7 a0 = am7.a0(i5);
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
                ((jo3) this.b).a((uo6) this.d, (ArrayList) this.c);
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
                DictationAsr.u0(str2, str3);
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
                vr3 vr3Var = (vr3) this.b;
                Runnable runnable = (Runnable) this.c;
                ur3 ur3Var = (ur3) this.d;
                vr3Var.getClass();
                runnable.run();
                Utilities.e.b(new vj3(vr3Var, ur3Var, (byte) 20));
                return;
            case 11:
                lt3 lt3Var = (lt3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = lt3Var.H;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = lt3Var.I;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 12:
                mu3 mu3Var = (mu3) this.b;
                ((nu3) this.c).a(mu3Var.a, mu3Var.b, (Exception) this.d);
                return;
            case 13:
                mu3 mu3Var2 = (mu3) this.b;
                ((nu3) this.c).N(mu3Var2.a, mu3Var2.b, (bm2) this.d);
                return;
            case 14:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 16:
                ((vy3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (bb7) this.d);
                return;
            case 17:
                pz3 pz3Var = (pz3) this.b;
                String str5 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = pz3Var.w;
                qz3 qz3Var = pz3Var.O;
                ArrayList arrayList10 = pz3Var.s;
                if (TextUtils.equals(str5, pz3Var.I)) {
                    pz3Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    pz3Var.E.clear();
                    pz3Var.n.clear();
                    pz3Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        pz3Var.y = tL_messages_stickers.stickers.size() + pz3Var.y;
                    }
                    pz3Var.J = pz3Var.I;
                    pz3Var.f();
                    gz3 gz3Var = qz3Var.b;
                    int i6 = gz3.r3;
                    gz3Var.G1(0, 0);
                    qz3Var.f.c(false);
                    qz3Var.e.n(false);
                    return;
                }
                return;
            case 18:
                b53 b53Var = (b53) this.b;
                hve hveVar = (hve) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    ur4 a = jte.a(b53Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    tr4 tr4Var = (tr4) a.a;
                    synchronized (tr4Var.c) {
                        try {
                            tr4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.b(new k04(hveVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    hveVar.a(th6);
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
                        de u0 = dk.u0(externalActionActivity, ii6.M0(2131743378, null), true);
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
                    cg4.g(e5, true);
                    return;
                }
            case 21:
                am7 am7Var2 = (am7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                zec zecVar = (zec) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = am7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((nb4) obj3).b));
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
                                        if (TLdeserialize.hash == ((nb4) arrayList12.get(i9)).b) {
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
                    cg4.g(e6, true);
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                }
                bm.f3(new a34(zecVar, arrayList13, b));
                return;
            case 22:
                gf4 gf4Var = (gf4) this.b;
                int[] iArr = (int[]) this.c;
                xe4 xe4Var = (xe4) this.d;
                gf4Var.l = null;
                gf4Var.k = true;
                int i10 = iArr[0] - 1;
                iArr[0] = i10;
                if (i10 == 0) {
                    xe4Var.run();
                    return;
                }
                return;
            case 23:
                hf4 hf4Var = (hf4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (hf4Var.Y != 3 || hf4Var.z) {
                    fileArr[0] = hf4Var.J0;
                } else {
                    fileArr[0] = hf4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 24:
                xf4 xf4Var = (xf4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = ih4.I;
                } else {
                    Integer num = (Integer) ih4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b3 = num.intValue();
                    }
                }
                xf4Var.a0(document, null, null, null, null, obj4, null, 0L, b3, xf4.N, 0L, false, 0);
                return;
            case 25:
                xf4 xf4Var2 = (xf4) this.b;
                zf4 zf4Var = (zf4) this.c;
                hf4 hf4Var2 = (hf4) this.d;
                if (((ArrayList) zf4Var.d).remove(hf4Var2)) {
                    xf4Var2.w.remove(hf4Var2.r);
                    zf4Var.b(hf4Var2.j);
                    return;
                }
                return;
            case 26:
                jg4 jg4Var = (jg4) this.b;
                File file = (File) this.c;
                ig4 ig4Var = (ig4) this.d;
                jg4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = jg4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, ig4Var.a);
                        sQLitePreparedStatement.bindInteger(3, ig4Var.b);
                        sQLitePreparedStatement.bindInteger(4, ig4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th8;
                    }
                } catch (Exception e7) {
                    cg4.g(e7, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 27:
                nj4 nj4Var = (nj4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                nj4Var.getClass();
                nj4.y0(tL_error2, nj4Var, m41.b0(nj4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    mj7.e1().edit().putBoolean("n_0", true).apply();
                    nj4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    ki4 ki4Var = new ki4(nj4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    ki4Var.y = new oi4(nj4Var, b3);
                    ki4Var.x = new oi4(nj4Var, b2);
                    nj4Var.presentFragment(ki4Var);
                    bm.g3(new si4(nj4Var, tL_chatlists_exportedChatlistInvite, 0 == true ? (byte) 1 : (byte) 0), 200L);
                    return;
                }
                return;
            case 28:
                aj4 aj4Var = (aj4) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar2 = aj4Var.n1;
                nj4.y0(tL_error3, eVar2, new m41(aj4Var.R1, null));
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    mj7.e1().edit().putBoolean("n_0", true).apply();
                    aj4Var.dismiss();
                    eVar2.getMessagesController().k3(true, null);
                    eVar2.presentFragment(new ki4(aj4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject3).invite));
                    return;
                }
                return;
            default:
                hj4 hj4Var = (hj4) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                fj4 fj4Var = (fj4) this.d;
                if (tL_error4 != null) {
                    m41.b0(hj4Var.a).t(ii6.M0(2131743437, null), null).j();
                    bm.r(fj4Var);
                    return;
                }
                return;
        }
    }
}
