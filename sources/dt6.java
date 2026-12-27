// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dt6(ab7 ab7Var, z97 z97Var, Runnable runnable) {
        this.a = (byte) 26;
        this.b = ab7Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        pn7 pn7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        usa usaVar;
        byte b = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                jt6 jt6Var = (jt6) this.b;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) jt6Var.U).currentAccount;
                kq7 w1 = kq7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(hk4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = ayb.j(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 1:
                kt6 kt6Var = (kt6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                xu6 xu6Var = kt6Var.K;
                xu6Var.O1(false, true);
                if (tL_error != null) {
                    if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131745676, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        xu6Var.P1(qo6.M0(2131745632, null), tL_error.text);
                        return;
                    }
                }
                if (kt6Var.r == null || kt6Var.s == null || kt6Var.w == null) {
                    xu6Var.a2(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", kt6Var.r);
                bundle.putString("phoneHash", kt6Var.s);
                bundle.putString("code", kt6Var.w);
                xu6Var.a2(5, true, bundle, false);
                return;
            case 2:
                ((cu6) this.b).y0.S1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 3:
                ((cu6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 4:
                cu6 cu6Var = (cu6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = qo6.M0(2131752522, null);
                alertDialog$Builder.a.X = qo6.a0("CancelLinkSuccess", null, 2131752523, ayb.k(new StringBuilder("+"), cu6Var.b, wn8.g()));
                alertDialog$Builder.j(qo6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new yt6(cu6Var, b));
                alertDialog$Builder.o();
                return;
            case 5:
                cu6 cu6Var2 = (cu6) this.b;
                Runnable runnable = (Runnable) this.c;
                jo2 jo2Var = cu6Var2.f;
                int i2 = 0;
                while (true) {
                    wo2[] wo2VarArr = jo2Var.f;
                    if (i2 >= wo2VarArr.length) {
                        runnable.run();
                        jo2Var.e = false;
                        return;
                    } else {
                        wo2VarArr[i2].E(0.0f);
                        i2++;
                    }
                }
            case 6:
                ((eq3) this.b).a((String) this.c);
                return;
            case 7:
                wu6 wu6Var = (wu6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                xu6 xu6Var2 = wu6Var.m0;
                SharedPreferences g1 = kq7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !xu6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    xu6Var2.i0++;
                    try {
                        xu6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        xu6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xu6Var2.getParentActivity());
                int i3 = ord.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, ord.v0(null, i3, false), null);
                alertDialog$Builder2.m(i3, null);
                alertDialog$Builder2.j(qo6.M0(2131751694, "Continue"), null);
                String M0 = qo6.M0(2131754231, "AllowFillNumber");
                df dfVar = alertDialog$Builder2.a;
                dfVar.X = M0;
                xu6Var2.n = xu6Var2.showDialog(dfVar, true, null);
                xu6Var2.g0 = true;
                return;
            case 8:
                wu6 wu6Var2 = (wu6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (wu6Var2.o()) {
                    df dfVar2 = new df(3, null, wu6Var2.getContext());
                    dfVar2.setOnCancelListener(new tu0(cancellationTokenSource, (byte) 12));
                    dfVar2.show();
                    wu6Var2.h0 = dfVar2;
                    return;
                }
                return;
            case 9:
                ((av6) this.b).i0((df) this.c);
                return;
            case 10:
                jx6 jx6Var = (jx6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                jx6Var.g0 = false;
                if (tL_error2 == null) {
                    bx6 t0 = jx6Var.t0();
                    jx6Var.n0.clear();
                    jx6Var.v0(t0);
                    return;
                }
                return;
            case 11:
                ax6 ax6Var = (ax6) this.b;
                TLObject tLObject = (TLObject) this.c;
                jx6 jx6Var2 = ax6Var.a;
                bx6 t02 = jx6Var2.t0();
                jx6Var2.m0.add(0, (TLRPC.TL_chatInviteExported) tLObject);
                TLRPC.ChatFull chatFull = jx6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    jx6Var2.getMessagesStorage().B1(jx6Var2.d.invitesCount, jx6Var2.n);
                }
                jx6Var2.v0(t02);
                return;
            case 12:
                File file = (File) this.b;
                byte[] bArr = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        file2.renameTo(file);
                        return;
                    } finally {
                    }
                } catch (IOException e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 13:
                xz6 xz6Var = (xz6) this.b;
                if (!((boolean[]) this.c)[0] && (pn7Var = xz6Var.U) != null) {
                    pn7Var.run();
                }
                xz6Var.U = null;
                return;
            case 14:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i4 = mediaController.o0 + 1;
                    mediaController.o0 = i4;
                    rle rleVar = mediaController.n0;
                    if (rleVar != null) {
                        rleVar.l0();
                    }
                    rle rleVar2 = new rle(false, false);
                    mediaController.n0 = rleVar2;
                    rleVar2.N = new re((Object) mediaController, i4, (byte) 8);
                    rleVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    rle rleVar3 = mediaController.n0;
                    if (rleVar3 != null) {
                        rleVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 15:
                k5 k5Var = (k5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                hk4.I(k5Var.a).a0(tL_document, null, 1, 1);
                return;
            case 16:
                df dfVar3 = (df) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    dfVar3.o((int) (f3.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
            case 17:
                MediaController mediaController2 = (MediaController) this.b;
                vh7 vh7Var = (vh7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(vh7Var, true);
                return;
            case 18:
                y23 y23Var = (y23) this.b;
                vh7 vh7Var2 = (vh7) this.c;
                MediaController mediaController3 = (MediaController) y23Var.c;
                rle rleVar4 = mediaController3.m0;
                if ((rleVar4 == null && mediaController3.I0 == null) || mediaController3.k0) {
                    return;
                }
                try {
                    rle rleVar5 = mediaController3.I0;
                    if (rleVar5 != null) {
                        U = rleVar5.U();
                        S = ((MediaController) y23Var.c).I0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f4 = U;
                        f2 = ((MediaController) y23Var.c).I0.J() / f4;
                        f = S / f4;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = rleVar4.U();
                        S = ((MediaController) y23Var.c).m0.S();
                        float f5 = U >= 0 ? S / U : 0.0f;
                        float J = ((MediaController) y23Var.c).m0.J() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) y23Var.c).x0 != 0.0f) {
                            return;
                        }
                        f = f5;
                        f2 = J;
                    }
                    MediaController mediaController4 = (MediaController) y23Var.c;
                    vh7Var2.j0 = (int) (U / 1000);
                    vh7Var2.b0 = f;
                    vh7Var2.i0 = (int) (S / 1000);
                    vh7Var2.e0 = S;
                    vh7Var2.f0 = U;
                    vh7Var2.g0 = f2;
                    if (f >= 0.0f && mediaController4.r0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) y23Var.c;
                        if (elapsedRealtime - mediaController5.s0 >= 1000) {
                            String str = mediaController5.r0;
                            mediaController5.s0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new h17(str, f, (byte) 0));
                        }
                    }
                    e38.f(vh7Var2.K1).k(e38.g2, Integer.valueOf(vh7Var2.i1()), Float.valueOf(f));
                    return;
                } catch (Exception e5) {
                    mk4.g(e5, true);
                    return;
                }
            case 19:
                p17 p17Var = (p17) this.b;
                vh7 vh7Var3 = (vh7) this.c;
                TLRPC.Document I0 = vh7Var3.I0();
                TLRPC.Document document = vh7Var3.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    p17Var.d.put(hk4.t(null, I0), vh7Var3);
                    hk4.I(p17Var.a.a).a0(I0, vh7Var3, 3, vh7.f6(vh7Var3.k) ? 2 : 0);
                    return;
                }
                return;
            case 20:
                q57 q57Var = (q57) this.b;
                njc njcVar = (njc) this.c;
                try {
                    q57Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    q57Var.getMessagesStorage().b.beginTransaction();
                    q57Var.getMessagesStorage().r1(njcVar.users, njcVar.chats, false, false);
                    SQLitePreparedStatement executeFast = q57Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < njcVar.categories.size(); i5++) {
                        v9c v9cVar = njcVar.categories.get(i5);
                        u9c u9cVar = v9cVar.category;
                        int i6 = u9cVar == u9c.c ? 1 : u9cVar == u9c.a ? 2 : u9cVar == u9c.b ? 3 : 0;
                        for (int i7 = 0; i7 < v9cVar.peers.size(); i7++) {
                            t9c t9cVar = v9cVar.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, vh7.F1(t9cVar.peer));
                            executeFast.bindInteger(2, i6);
                            executeFast.bindDouble(3, t9cVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    q57Var.getMessagesStorage().b.commitTransaction();
                    an.h3(new p27(q57Var, (byte) 9));
                    return;
                } catch (Exception e6) {
                    mk4.g(e6, true);
                    return;
                }
            case 21:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() != 0 || runnable2 == null) {
                    return;
                }
                an.h3(runnable2);
                return;
            case 22:
                boolean[] zArr = (boolean[]) this.b;
                g47 g47Var = (g47) this.c;
                if (zArr[0]) {
                    return;
                }
                g47Var.run();
                zArr[0] = true;
                return;
            case 23:
                q57 q57Var2 = (q57) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = q57Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        q57Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
                        return;
                    }
                    an.h3(new l27(q57Var2, tL_messages_stickerSet, b2));
                    return;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            case 24:
                z15 z15Var = (z15) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((q57) z15Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                return;
            case 25:
                is isVar = (is) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((q57) isVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                e38.e().k(e38.d5, new Object[0]);
                return;
            case 26:
                ab7 ab7Var = (ab7) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ab7Var.getClass();
                runnable3.run();
                return;
            case 27:
                ab7 ab7Var2 = (ab7) this.b;
                kx8 kx8Var = (kx8) this.c;
                sb7 sb7Var = ab7Var2.h;
                ab7Var2.t = kx8Var;
                gd4 gd4Var = new gd4(ab7Var2, kx8Var);
                kx8Var.y(gd4Var);
                ab7Var2.u = gd4Var;
                try {
                    sb7Var.l.p(0, kx8Var);
                } catch (RemoteException e7) {
                    rmf.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((ia7) sb7Var.p.b).a.setActive(true);
                ab7Var2.s = new gx8(kx8Var.U(), 0, kx8Var.R0(), kx8Var.Q0(), kx8Var.Q0(), 0, kx8Var.k(), kx8Var.x0(), kx8Var.F0(), kx8Var.B(), kx8Var.T0(), 0, kx8Var.m0(18) ? kx8Var.g0() : t67.M, kx8Var.m0(22) ? kx8Var.D() : 1.0f, 1.0f, kx8Var.m0(21) ? kx8Var.F() : c20.i, 0, kx8Var.m0(28) ? kx8Var.h0() : g93.d, kx8Var.H(), kx8Var.m0(23) ? kx8Var.l() : 0, kx8Var.m0(23) && kx8Var.z0(), kx8Var.s(), 1, kx8Var.v0(), kx8Var.h(), kx8Var.g(), kx8Var.f(), kx8Var.U0(), kx8Var.O0(), kx8Var.X(), kx8Var.x(), kx8Var.m0(30) ? kx8Var.f0() : g6e.b, kx8Var.G0());
                ab7Var2.f(kx8Var.q());
                return;
            case 28:
                i06 i06Var = (i06) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    usaVar = (usa) i06Var.a;
                    i4h.l(usaVar, "SessionResult must not be null");
                } catch (InterruptedException e8) {
                    e = e8;
                    rmf.h("MediaSessionLegacyStub", "Custom command failed", e);
                    usaVar = new usa(-1);
                } catch (CancellationException e9) {
                    rmf.h("MediaSessionLegacyStub", "Custom command cancelled", e9);
                    usaVar = new usa(1);
                } catch (ExecutionException e10) {
                    e = e10;
                    rmf.h("MediaSessionLegacyStub", "Custom command failed", e);
                    usaVar = new usa(-1);
                }
                resultReceiver.send(usaVar.a, usaVar.b);
                return;
            default:
                ((fy2) this.b).accept((bd7) this.c);
                return;
        }
    }

    public /* synthetic */ dt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
