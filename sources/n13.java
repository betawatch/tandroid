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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n13(ee4 ee4Var, im7 im7Var, String str) {
        this.a = (byte) 23;
        this.b = ee4Var;
        this.d = im7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05df  */
    /* JADX WARN: Type inference failed for: r7v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        String str;
        TLRPC.User user;
        byte b;
        SQLiteCursor sQLiteCursor2;
        int i;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        byte b2 = 9;
        byte b3 = 4;
        byte b4 = 3;
        b4 = 3;
        byte b5 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r10 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                je1 je1Var = (je1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                l13 l13Var = (l13) je1Var.f;
                l13Var.getClass();
                try {
                    ((sl4) l13Var.d.d).G(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = l13Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                wxb wxbVar = (wxb) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                k0c k0cVar = (k0c) this.d;
                wxbVar.setText(charSequence);
                r1c.X(wxbVar.getTextView(), p0c.v6, k0cVar);
                return;
            case 2:
                om3 om3Var = (om3) this.b;
                pj1 pj1Var = (pj1) this.c;
                e eVar = (e) this.d;
                om3Var.removeSelfFromStack();
                pj1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                om3 om3Var2 = (om3) this.b;
                nm3 nm3Var = (nm3) this.c;
                int length = ((Object[]) this.d).length;
                om3Var2.P4(nm3Var);
                bm3 bm3Var = om3Var2.A0;
                if (bm3Var == null || bm3Var.getVisibility() != 0) {
                    return;
                }
                om3Var2.A0.d();
                return;
            case 4:
                em3 em3Var = (em3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vj7 vj7Var = (vj7) this.d;
                boolean z2 = zArr[0];
                om3 om3Var3 = em3Var.b;
                if (z2) {
                    om3Var3.presentFragment(new hi4(vj7Var, null));
                    return;
                } else {
                    yi4.W0(om3Var3, vj7Var, null);
                    return;
                }
            case 5:
                en3 en3Var = (en3) this.b;
                en7 en7Var = (en7) this.c;
                dn3 dn3Var = (dn3) this.d;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = en7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    arrayList2.add(Long.valueOf(queryFinalized.longValue(0)));
                                    j = Math.max(j, queryFinalized.longValue(1));
                                    str = queryFinalized.stringValue(2);
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        zf4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        bm.g3(new rh7((Object) en3Var, (Object) arrayList, j, (Object) str, (Object) dn3Var, (byte) 6));
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                sQLiteCursor = queryFinalized;
                                z = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList k0 = en7Var.k0(arrayList2);
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        long longValue = ((Long) obj).longValue();
                        int size2 = k0.size();
                        byte b6 = b5;
                        while (true) {
                            if (b5 < size2) {
                                Object obj2 = k0.get(b5);
                                ?? r9 = b5 + 1;
                                user = (TLRPC.User) obj2;
                                if (user != null) {
                                    b = r9;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    b = r9;
                                }
                                b5 = b;
                            } else {
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList.add(user);
                        }
                        b5 = b6;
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
                bm.g3(new rh7((Object) en3Var, (Object) arrayList, j, (Object) str, (Object) dn3Var, (byte) 6));
                return;
            case 6:
                mo3 mo3Var = (mo3) this.b;
                HashSet hashSet = (HashSet) this.c;
                bo3 bo3Var = (bo3) this.d;
                int i3 = mo3Var.t0;
                pk7 u1 = pk7.u1(i3);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? u1.S : u1.R;
                    en7 a0 = en7.a0(i3);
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
                bm.g3(bo3Var);
                return;
            case 7:
                ((ko3) this.b).a((kp6) this.d, (ArrayList) this.c);
                return;
            case 8:
                wo3 wo3Var = (wo3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                uo3 uo3Var = (uo3) this.d;
                wo3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                wo3Var.b();
                uo3Var.d(null, null);
                return;
            case 9:
                cq3 cq3Var = (cq3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                cq3Var.getClass();
                DictationAsr.F0(str4, str5);
                cq3Var.D(str4);
                return;
            case 10:
                cq3 cq3Var2 = (cq3) this.b;
                String str6 = (String) this.c;
                vo3 vo3Var = (vo3) this.d;
                if (cq3Var2.r == 4) {
                    cq3Var2.J(3);
                    cq3Var2.y(str6);
                    cq3Var2.w.e(vo3Var.a(), false);
                    cq3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                yr3 yr3Var = (yr3) this.b;
                Runnable runnable = (Runnable) this.c;
                xr3 xr3Var = (xr3) this.d;
                yr3Var.getClass();
                runnable.run();
                Utilities.e.b(new uj3(yr3Var, xr3Var, (byte) 20));
                return;
            case 12:
                ot3 ot3Var = (ot3) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = ot3Var.H;
                arrayList5.clear();
                arrayList5.addAll(arrayList3);
                ArrayList arrayList6 = ot3Var.I;
                arrayList6.clear();
                arrayList6.addAll(arrayList4);
                return;
            case 13:
                nu3 nu3Var = (nu3) this.b;
                ((ou3) this.c).a(nu3Var.a, nu3Var.b, (Exception) this.d);
                return;
            case 14:
                nu3 nu3Var2 = (nu3) this.b;
                ((ou3) this.c).N(nu3Var2.a, nu3Var2.b, (bm2) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((wy3) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (fc7) this.d);
                return;
            case 18:
                pz3 pz3Var = (pz3) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList7 = pz3Var.w;
                qz3 qz3Var = pz3Var.O;
                ArrayList arrayList8 = pz3Var.s;
                if (TextUtils.equals(str7, pz3Var.I)) {
                    pz3Var.y = 0;
                    arrayList8.clear();
                    arrayList7.clear();
                    pz3Var.E.clear();
                    pz3Var.n.clear();
                    pz3Var.y++;
                    arrayList8.add(null);
                    arrayList7.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList8.addAll(tL_messages_stickers.stickers);
                        pz3Var.y = tL_messages_stickers.stickers.size() + pz3Var.y;
                    }
                    pz3Var.J = pz3Var.I;
                    pz3Var.f();
                    fz3 fz3Var = qz3Var.b;
                    int i4 = fz3.o3;
                    fz3Var.H1(0, 0);
                    qz3Var.f.c(false);
                    qz3Var.e.n(false);
                    return;
                }
                return;
            case 19:
                x43 x43Var = (x43) this.b;
                mye myeVar = (mye) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    ur4 a = owe.a(x43Var.a);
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
                    a.a.c(new k04(myeVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    myeVar.a(th6);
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
                de deVar = (de) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList9 = ExternalActionActivity.y;
                try {
                    deVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        de u0 = dk.u0(externalActionActivity, wi6.M0(2131743297, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new bg(externalActionActivity, tL_error, b2));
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
                    zf4.g(e7, true);
                    return;
                }
            case 22:
                en7 en7Var2 = (en7) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                qhc qhcVar = (qhc) this.d;
                ArrayList arrayList11 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = en7Var2.b;
                        ArrayList arrayList12 = new ArrayList();
                        int size3 = arrayList10.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj3 = arrayList10.get(i5);
                            i5++;
                            arrayList12.add(Long.valueOf(((kb4) obj3).b));
                            arrayList11.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList12) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i6 = -1;
                                    for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                        if (TLdeserialize.hash == ((kb4) arrayList10.get(i7)).b) {
                                            i6 = i7;
                                        }
                                    }
                                    if (i6 >= 0 && i6 < arrayList11.size()) {
                                        arrayList11.set(i6, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e8) {
                        zf4.g(e8, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    bm.g3(new z24(qhcVar, arrayList11, b2));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                ee4 ee4Var = (ee4) this.b;
                im7 im7Var = (im7) this.d;
                String str8 = (String) this.c;
                be4.g.put(Long.valueOf(ee4Var.c), im7Var);
                be4.h(str8).b(ee4Var);
                return;
            case 24:
                df4 df4Var = (df4) this.b;
                int[] iArr = (int[]) this.c;
                ue4 ue4Var = (ue4) this.d;
                df4Var.l = null;
                df4Var.k = true;
                int i8 = iArr[0] - 1;
                iArr[0] = i8;
                if (i8 == 0) {
                    ue4Var.run();
                    return;
                }
                return;
            case 25:
                ef4 ef4Var = (ef4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (ef4Var.Z != 3 || ef4Var.A) {
                    fileArr[0] = ef4Var.K0;
                } else {
                    fileArr[0] = ef4Var.M0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                uf4 uf4Var = (uf4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = fh4.I;
                } else {
                    Integer num = (Integer) fh4.J.get(Long.valueOf(document.id));
                    if (num != null) {
                        b4 = num.intValue();
                    }
                }
                uf4Var.b0(document, null, null, null, null, obj4, null, 0L, b4, uf4.N, 0L, false, 0);
                return;
            case 27:
                uf4 uf4Var2 = (uf4) this.b;
                wf4 wf4Var = (wf4) this.c;
                ef4 ef4Var2 = (ef4) this.d;
                if (((ArrayList) wf4Var.d).remove(ef4Var2)) {
                    uf4Var2.w.remove(ef4Var2.s);
                    wf4Var.b(ef4Var2.j);
                    return;
                }
                return;
            case 28:
                gg4 gg4Var = (gg4) this.b;
                File file = (File) this.c;
                fg4 fg4Var = (fg4) this.d;
                gg4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = gg4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, fg4Var.a);
                        sQLitePreparedStatement.bindInteger(3, fg4Var.b);
                        sQLitePreparedStatement.bindInteger(4, fg4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e9) {
                        zf4.g(e9, true);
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
                kj4 kj4Var = (kj4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                kj4Var.getClass();
                kj4.y0(tL_error2, kj4Var, j41.b0(kj4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    pk7.e1().edit().putBoolean("n_0", true).apply();
                    kj4Var.getMessagesController().m3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    hi4 hi4Var = new hi4(kj4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    hi4Var.y = new li4(kj4Var, b4);
                    hi4Var.x = new li4(kj4Var, b3);
                    kj4Var.presentFragment(hi4Var);
                    bm.h3(new pi4(kj4Var, tL_chatlists_exportedChatlistInvite, b5), 200L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ n13(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
