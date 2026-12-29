// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dn6(l57 l57Var, j47 j47Var, Runnable runnable) {
        this.a = (byte) 28;
        this.b = l57Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        lh7 lh7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        byte b = 9;
        byte b2 = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                en6 en6Var = (en6) this.b;
                String str = (String) this.c;
                nkc nkcVar = en6Var.n.current_algo;
                boolean z = nkcVar instanceof okc;
                byte[] c = z ? i0i.c(nm.k1(str), (okc) nkcVar) : null;
                bn6 bn6Var = new bn6(en6Var, r6);
                if (z) {
                    j6d j6dVar = en6Var.n;
                    p5c d = i0i.d(c, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar);
                    if (d == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        bn6Var.run(null, tL_error);
                        return;
                    } else {
                        hrd hrdVar = new hrd();
                        hrdVar.password = d;
                        i = ((e) en6Var.H).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(hrdVar, bn6Var, 10);
                        return;
                    }
                }
                return;
            case 1:
                xn6 xn6Var = (xn6) this.b;
                c8d c8dVar = (c8d) this.c;
                xn6Var.U.O1(false, false);
                nm.x1(xn6Var.U.fragmentView.findFocus());
                xn6Var.U.S1((d8d) c8dVar, true);
                TLRPC.FileLocation fileLocation = xn6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new dn6(xn6Var, fileLocation, r6));
                    return;
                }
                return;
            case 2:
                xn6 xn6Var2 = (xn6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i2 = ((e) xn6Var2.U).currentAccount;
                mk7 w1 = mk7.w1(i2);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pg4.B(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    w1.L2 = mob.k(sb, fileLocation2.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 3:
                yn6 yn6Var = (yn6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                kp6 kp6Var = yn6Var.K;
                kp6Var.O1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131745643, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                        return;
                    }
                }
                if (yn6Var.r == null || yn6Var.s == null || yn6Var.w == null) {
                    kp6Var.a2(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", yn6Var.r);
                bundle.putString("phoneHash", yn6Var.s);
                bundle.putString("code", yn6Var.w);
                kp6Var.a2(5, true, bundle, false);
                return;
            case 4:
                ((po6) this.b).y0.S1((d8d) ((TLObject) this.c), false);
                return;
            case 5:
                ((po6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 6:
                po6 po6Var = (po6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = fj6.M0(2131752522, null);
                alertDialog$Builder.a.X = fj6.a0("CancelLinkSuccess", null, 2131752523, mob.l(new StringBuilder("+"), po6Var.b, kh8.g()));
                alertDialog$Builder.j(fj6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new lo6(po6Var, b2));
                alertDialog$Builder.o();
                return;
            case 7:
                po6 po6Var2 = (po6) this.b;
                Runnable runnable = (Runnable) this.c;
                vl2 vl2Var = po6Var2.f;
                int i3 = 0;
                while (true) {
                    im2[] im2VarArr = vl2Var.f;
                    if (i3 >= im2VarArr.length) {
                        runnable.run();
                        vl2Var.e = false;
                        return;
                    } else {
                        im2VarArr[i3].E(0.0f);
                        i3++;
                    }
                }
            case 8:
                ((fn3) this.b).a((String) this.c);
                return;
            case 9:
                jp6 jp6Var = (jp6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                kp6 kp6Var2 = jp6Var.m0;
                SharedPreferences g1 = mk7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !kp6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    kp6Var2.i0++;
                    try {
                        kp6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        kp6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var2.getParentActivity());
                int i4 = yle.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, yle.v0(null, i4, false), null);
                alertDialog$Builder2.m(i4, null);
                alertDialog$Builder2.j(fj6.M0(2131751694, "Continue"), null);
                String M0 = fj6.M0(2131754231, "AllowFillNumber");
                ze zeVar = alertDialog$Builder2.a;
                zeVar.X = M0;
                kp6Var2.n = kp6Var2.showDialog(zeVar, true, null);
                kp6Var2.g0 = true;
                return;
            case 10:
                jp6 jp6Var2 = (jp6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (jp6Var2.o()) {
                    ze zeVar2 = new ze(3, null, jp6Var2.getContext());
                    zeVar2.setOnCancelListener(new vt0(cancellationTokenSource, (byte) 12));
                    zeVar2.show();
                    jp6Var2.h0 = zeVar2;
                    return;
                }
                return;
            case 11:
                ((np6) this.b).i0((ze) this.c);
                return;
            case 12:
                sr6 sr6Var = (sr6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                sr6Var.g0 = false;
                if (tL_error3 == null) {
                    mr6 t0 = sr6Var.t0();
                    sr6Var.n0.clear();
                    sr6Var.v0(t0);
                    return;
                }
                return;
            case 13:
                nk4 nk4Var = (nk4) this.b;
                TLObject tLObject = (TLObject) this.c;
                sr6 sr6Var2 = (sr6) nk4Var.a;
                mr6 t02 = sr6Var2.t0();
                sr6Var2.m0.add(0, (o2c) tLObject);
                dxb dxbVar = sr6Var2.d;
                if (dxbVar != null) {
                    dxbVar.invitesCount++;
                    sr6Var2.getMessagesStorage().C1(sr6Var2.d.invitesCount, sr6Var2.n);
                }
                sr6Var2.v0(t02);
                return;
            case 14:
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
                    ug4.g(e2, true);
                    return;
                }
            case 15:
                gu6 gu6Var = (gu6) this.b;
                if (!((boolean[]) this.c)[0] && (lh7Var = gu6Var.U) != null) {
                    lh7Var.run();
                }
                gu6Var.U = null;
                return;
            case 16:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i5 = mediaController.o0 + 1;
                    mediaController.o0 = i5;
                    yff yffVar = mediaController.n0;
                    if (yffVar != null) {
                        yffVar.l0();
                    }
                    yff yffVar2 = new yff(false, false);
                    mediaController.n0 = yffVar2;
                    yffVar2.N = new ne(mediaController, i5, (byte) 9);
                    yffVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    yff yffVar3 = mediaController.n0;
                    if (yffVar3 != null) {
                        yffVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 17:
                j5 j5Var = (j5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                pg4.I(j5Var.a).a0(tL_document, null, 1, 1);
                return;
            case 18:
                ze zeVar3 = (ze) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    zeVar3.o((int) (f3.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
            case 19:
                MediaController mediaController2 = (MediaController) this.b;
                dc7 dc7Var = (dc7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(dc7Var, true);
                return;
            case 20:
                f03 f03Var = (f03) this.b;
                dc7 dc7Var2 = (dc7) this.c;
                MediaController mediaController3 = (MediaController) f03Var.c;
                yff yffVar4 = mediaController3.m0;
                if ((yffVar4 == null && mediaController3.I0 == null) || mediaController3.k0) {
                    return;
                }
                try {
                    yff yffVar5 = mediaController3.I0;
                    if (yffVar5 != null) {
                        U = yffVar5.U();
                        S = ((MediaController) f03Var.c).I0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f4 = U;
                        f2 = ((MediaController) f03Var.c).I0.J() / f4;
                        f = S / f4;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = yffVar4.U();
                        S = ((MediaController) f03Var.c).m0.S();
                        f = U >= 0 ? S / U : 0.0f;
                        float J = ((MediaController) f03Var.c).m0.J() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) f03Var.c).x0 != 0.0f) {
                            return;
                        } else {
                            f2 = J;
                        }
                    }
                    MediaController mediaController4 = (MediaController) f03Var.c;
                    dc7Var2.j0 = (int) (U / 1000);
                    dc7Var2.b0 = f;
                    dc7Var2.i0 = (int) (S / 1000);
                    dc7Var2.e0 = S;
                    dc7Var2.f0 = U;
                    dc7Var2.g0 = f2;
                    if (f >= 0.0f && mediaController4.r0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) f03Var.c;
                        if (elapsedRealtime - mediaController5.s0 >= 1000) {
                            String str2 = mediaController5.r0;
                            mediaController5.s0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new pv6(str2, f, (byte) 0));
                        }
                    }
                    ex7.f(dc7Var2.K1).k(ex7.g2, Integer.valueOf(dc7Var2.j1()), Float.valueOf(f));
                    return;
                } catch (Exception e5) {
                    ug4.g(e5, true);
                    return;
                }
            case 21:
                xv6 xv6Var = (xv6) this.b;
                dc7 dc7Var3 = (dc7) this.c;
                TLRPC.Document I0 = dc7Var3.I0();
                TLRPC.Document document = dc7Var3.o3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    xv6Var.d.put(pg4.t(null, I0), dc7Var3);
                    pg4.I(xv6Var.a.a).a0(I0, dc7Var3, 3, dc7.h6(dc7Var3.k) ? (byte) 2 : (byte) 0);
                    return;
                }
                return;
            case 22:
                zz6 zz6Var = (zz6) this.b;
                kad kadVar = (kad) this.c;
                try {
                    zz6Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    zz6Var.getMessagesStorage().b.beginTransaction();
                    zz6Var.getMessagesStorage().s1(kadVar.users, kadVar.chats, false, false);
                    SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i6 = 0; i6 < kadVar.categories.size(); i6++) {
                        ovc ovcVar = kadVar.categories.get(i6);
                        nvc nvcVar = ovcVar.category;
                        int i7 = nvcVar == nvc.c ? 1 : nvcVar == nvc.a ? 2 : nvcVar == nvc.b ? 3 : 0;
                        for (int i8 = 0; i8 < ovcVar.peers.size(); i8++) {
                            mvc mvcVar = ovcVar.peers.get(i8);
                            executeFast.requery();
                            executeFast.bindLong(1, dc7.G1(mvcVar.peer));
                            executeFast.bindInteger(2, i7);
                            executeFast.bindDouble(3, mvcVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    zz6Var.getMessagesStorage().b.commitTransaction();
                    nm.h3(new mz6(zz6Var, b));
                    return;
                } catch (Exception e6) {
                    ug4.g(e6, true);
                    return;
                }
            case 23:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() != 0 || runnable2 == null) {
                    return;
                }
                nm.h3(runnable2);
                return;
            case 24:
                boolean[] zArr = (boolean[]) this.b;
                ry6 ry6Var = (ry6) this.c;
                if (zArr[0]) {
                    return;
                }
                ry6Var.run();
                zArr[0] = true;
                return;
            case 25:
                zz6 zz6Var2 = (zz6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = zz6Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        zz6Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.set == null) {
                        return;
                    }
                    nm.h3(new uw6(zz6Var2, tL_messages_stickerSet, b3));
                    return;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 26:
                ay4 ay4Var = (ay4) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((zz6) ay4Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                return;
            case 27:
                vr vrVar = (vr) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((zz6) vrVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                ex7.e().k(ex7.d5, new Object[0]);
                return;
            case 28:
                l57 l57Var = (l57) this.b;
                Runnable runnable3 = (Runnable) this.c;
                l57Var.getClass();
                runnable3.run();
                return;
            default:
                l57 l57Var2 = (l57) this.b;
                sq8 sq8Var = (sq8) this.c;
                d67 d67Var = l57Var2.h;
                l57Var2.t = sq8Var;
                s94 s94Var = new s94(l57Var2, sq8Var);
                sq8Var.y(s94Var);
                l57Var2.u = s94Var;
                try {
                    d67Var.l.A(0, sq8Var);
                } catch (RemoteException e7) {
                    tgg.e("MediaSessionImpl", "Exception in using media1 API", e7);
                }
                ((s47) d67Var.p.b).a.setActive(true);
                l57Var2.s = new oq8(sq8Var.U(), 0, sq8Var.R0(), sq8Var.Q0(), sq8Var.Q0(), 0, sq8Var.j(), sq8Var.x0(), sq8Var.F0(), sq8Var.B(), sq8Var.T0(), 0, sq8Var.m0(18) ? sq8Var.g0() : c17.M, sq8Var.m0(22) ? sq8Var.D() : 1.0f, 1.0f, sq8Var.m0(21) ? sq8Var.F() : n10.i, 0, sq8Var.m0(28) ? sq8Var.h0() : l63.d, sq8Var.H(), sq8Var.m0(23) ? sq8Var.l() : 0, sq8Var.m0(23) && sq8Var.z0(), sq8Var.s(), 1, sq8Var.v0(), sq8Var.h(), sq8Var.g(), sq8Var.f(), sq8Var.U0(), sq8Var.O0(), sq8Var.X(), sq8Var.x(), sq8Var.m0(30) ? sq8Var.f0() : l0f.b, sq8Var.G0());
                l57Var2.f(sq8Var.q());
                return;
        }
    }

    public /* synthetic */ dn6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
