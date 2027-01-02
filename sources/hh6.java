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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hh6(gz6 gz6Var, ey6 ey6Var, Runnable runnable) {
        this.a = (byte) 28;
        this.b = gz6Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        xa7 xa7Var;
        boolean z;
        long U;
        long S;
        float f;
        float f2;
        MediaController mediaController;
        uzc uzcVar;
        NativeByteBuffer byteBufferValue;
        byte b = 12;
        byte b2 = 3;
        jpd jpdVar = null;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                ih6 ih6Var = (ih6) this.b;
                String str = (String) this.c;
                rlc rlcVar = ih6Var.n.current_algo;
                boolean z2 = rlcVar instanceof slc;
                byte[] c = z2 ? x8i.c(pm.k1(str), (slc) rlcVar) : null;
                fh6 fh6Var = new fh6(ih6Var, r6);
                if (z2) {
                    oed oedVar = ih6Var.n;
                    yyb d = x8i.d(c, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar);
                    if (d == null) {
                        bvb bvbVar = new bvb();
                        bvbVar.text = "PASSWORD_HASH_INVALID";
                        fh6Var.run(null, bvbVar);
                        return;
                    } else {
                        o0e o0eVar = new o0e();
                        o0eVar.password = d;
                        i = ((e) ih6Var.H).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(o0eVar, fh6Var, 10);
                        return;
                    }
                }
                return;
            case 1:
                bi6 bi6Var = (bi6) this.b;
                hgd hgdVar = (hgd) this.c;
                bi6Var.U.O1(false, false);
                pm.x1(bi6Var.U.fragmentView.findFocus());
                bi6Var.U.S1((igd) hgdVar, true);
                TLRPC.FileLocation fileLocation = bi6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new hh6(bi6Var, fileLocation, r6));
                    return;
                }
                return;
            case 2:
                bi6 bi6Var2 = (bi6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i2 = ((e) bi6Var2.U).currentAccount;
                rd7 w1 = rd7.w1(i2);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(sc4.B(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    w1.L2 = dja.k(sb, fileLocation2.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 3:
                di6 di6Var = (di6) this.b;
                bvb bvbVar2 = (bvb) this.c;
                pj6 pj6Var = di6Var.K;
                pj6Var.O1(false, true);
                if (bvbVar2 != null) {
                    if (bvbVar2.text.equals("2FA_RECENT_CONFIRM")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131745643, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        pj6Var.P1(md6.M0(2131745599, null), bvbVar2.text);
                        return;
                    }
                }
                if (di6Var.r == null || di6Var.s == null || di6Var.w == null) {
                    pj6Var.a2(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", di6Var.r);
                bundle.putString("phoneHash", di6Var.s);
                bundle.putString("code", di6Var.w);
                pj6Var.a2(5, true, bundle, false);
                return;
            case 4:
                ((ui6) this.b).y0.S1((igd) ((TLObject) this.c), false);
                return;
            case 5:
                ((ui6) this.b).k0 = ((bvb) this.c).text;
                return;
            case 6:
                ui6 ui6Var = (ui6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = md6.M0(2131752522, null);
                alertDialog$Builder.a.X = md6.a0("CancelLinkSuccess", null, 2131752523, dja.l(new StringBuilder("+"), ui6Var.b, x98.g()));
                alertDialog$Builder.j(md6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new qi6(ui6Var, b2));
                alertDialog$Builder.o();
                return;
            case 7:
                ui6 ui6Var2 = (ui6) this.b;
                Runnable runnable = (Runnable) this.c;
                mj2 mj2Var = ui6Var2.f;
                int i3 = 0;
                while (true) {
                    zj2[] zj2VarArr = mj2Var.f;
                    if (i3 >= zj2VarArr.length) {
                        runnable.run();
                        mj2Var.e = false;
                        return;
                    } else {
                        zj2VarArr[i3].E(0.0f);
                        i3++;
                    }
                }
            case 8:
                ((ik3) this.b).a((String) this.c);
                return;
            case 9:
                oj6 oj6Var = (oj6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                pj6 pj6Var2 = oj6Var.n0;
                SharedPreferences g1 = rd7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !pj6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    pj6Var2.i0++;
                    try {
                        pj6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        pj6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pj6Var2.getParentActivity());
                int i4 = eve.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, eve.v0(null, i4, false), null);
                alertDialog$Builder2.m(i4, null);
                alertDialog$Builder2.j(md6.M0(2131751694, "Continue"), null);
                String M0 = md6.M0(2131754231, "AllowFillNumber");
                bf bfVar = alertDialog$Builder2.a;
                bfVar.X = M0;
                pj6Var2.n = pj6Var2.showDialog(bfVar, true, null);
                pj6Var2.g0 = true;
                return;
            case 10:
                oj6 oj6Var2 = (oj6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (oj6Var2.o()) {
                    bf bfVar2 = new bf(3, null, oj6Var2.getContext());
                    bfVar2.setOnCancelListener(new ht0(cancellationTokenSource, b));
                    bfVar2.show();
                    oj6Var2.i0 = bfVar2;
                    return;
                }
                return;
            case 11:
                ((sj6) this.b).g0((bf) this.c);
                return;
            case 12:
                ul6 ul6Var = (ul6) this.b;
                bvb bvbVar3 = (bvb) this.c;
                ul6Var.g0 = false;
                if (bvbVar3 == null) {
                    pl6 t0 = ul6Var.t0();
                    ul6Var.n0.clear();
                    ul6Var.v0(t0);
                    return;
                }
                return;
            case 13:
                kg4 kg4Var = (kg4) this.b;
                TLObject tLObject = (TLObject) this.c;
                ul6 ul6Var2 = (ul6) kg4Var.a;
                pl6 t02 = ul6Var2.t0();
                ul6Var2.m0.add(0, (cvb) tLObject);
                nlb nlbVar = ul6Var2.d;
                if (nlbVar != null) {
                    nlbVar.invitesCount++;
                    ul6Var2.getMessagesStorage().C1(ul6Var2.d.invitesCount, ul6Var2.n);
                }
                ul6Var2.v0(t02);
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
                    xc4.g(e2, true);
                    return;
                }
            case 15:
                do6 do6Var = (do6) this.b;
                if (!((boolean[]) this.c)[0] && (xa7Var = do6Var.U) != null) {
                    xa7Var.run();
                }
                do6Var.U = null;
                return;
            case 16:
                MediaController mediaController2 = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i5 = mediaController2.o0 + 1;
                    mediaController2.o0 = i5;
                    aof aofVar = mediaController2.n0;
                    if (aofVar != null) {
                        aofVar.l0();
                    }
                    aof aofVar2 = new aof(false, false);
                    mediaController2.n0 = aofVar2;
                    aofVar2.N = new pe(mediaController2, i5, b);
                    aofVar2.i0(Uri.fromFile(file3), "other");
                    mediaController2.n0.w0(3);
                    mediaController2.n0.g0();
                    return;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    aof aofVar3 = mediaController2.n0;
                    if (aofVar3 != null) {
                        aofVar3.l0();
                        mediaController2.n0 = null;
                        return;
                    }
                    return;
                }
            case 17:
                l5 l5Var = (l5) this.b;
                rsb rsbVar = (rsb) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                sc4.I(l5Var.a).a0(rsbVar, null, 1, 1);
                return;
            case 18:
                bf bfVar3 = (bf) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    bfVar3.o((int) (f3.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    return;
                }
            case 19:
                MediaController mediaController3 = (MediaController) this.b;
                n57 n57Var = (n57) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController3.P(n57Var, true);
                return;
            case 20:
                qx2 qx2Var = (qx2) this.b;
                n57 n57Var2 = (n57) this.c;
                MediaController mediaController4 = (MediaController) qx2Var.c;
                aof aofVar4 = mediaController4.m0;
                if ((aofVar4 == null && mediaController4.I0 == null) || mediaController4.k0) {
                    return;
                }
                try {
                    aof aofVar5 = mediaController4.I0;
                    if (aofVar5 != null) {
                        U = aofVar5.U();
                        S = ((MediaController) qx2Var.c).I0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f4 = U;
                        f2 = ((MediaController) qx2Var.c).I0.J() / f4;
                        f = S / f4;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = aofVar4.U();
                        S = ((MediaController) qx2Var.c).m0.S();
                        float f5 = U >= 0 ? S / U : 0.0f;
                        float J = ((MediaController) qx2Var.c).m0.J() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) qx2Var.c).x0 != 0.0f) {
                            return;
                        }
                        f = f5;
                        f2 = J;
                    }
                    mediaController = (MediaController) qx2Var.c;
                    z = true;
                } catch (Exception e5) {
                    e = e5;
                    z = true;
                }
                try {
                    n57Var2.j0 = (int) (U / 1000);
                    n57Var2.b0 = f;
                    n57Var2.i0 = (int) (S / 1000);
                    n57Var2.e0 = S;
                    n57Var2.f0 = U;
                    n57Var2.g0 = f2;
                    if (f >= 0.0f && mediaController.r0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) qx2Var.c;
                        if (elapsedRealtime - mediaController5.s0 >= 1000) {
                            String str2 = mediaController5.r0;
                            mediaController5.s0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new kp6(str2, f, (byte) 0));
                        }
                    }
                    jq7.f(n57Var2.K1).k(jq7.g2, Integer.valueOf(n57Var2.j1()), Float.valueOf(f));
                    return;
                } catch (Exception e6) {
                    e = e6;
                    xc4.g(e, z);
                    return;
                }
            case 21:
                sp6 sp6Var = (sp6) this.b;
                n57 n57Var3 = (n57) this.c;
                dsb I0 = n57Var3.I0();
                dsb dsbVar = n57Var3.o3;
                if (dsbVar != null) {
                    I0 = dsbVar;
                }
                if (I0 != null) {
                    sp6Var.d.put(sc4.t(null, I0), n57Var3);
                    sc4.I(sp6Var.a.a).a0(I0, n57Var3, 3, n57.h6(n57Var3.k) ? (byte) 2 : (byte) 0);
                    return;
                }
                return;
            case 22:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() != 0 || runnable2 == null) {
                    return;
                }
                pm.h3(runnable2);
                return;
            case 23:
                boolean[] zArr = (boolean[]) this.b;
                ns6 ns6Var = (ns6) this.c;
                if (zArr[0]) {
                    return;
                }
                ns6Var.run();
                zArr[0] = true;
                return;
            case 24:
                ut6 ut6Var = (ut6) this.b;
                uzc uzcVar2 = (uzc) this.c;
                try {
                    SQLiteCursor queryFinalized = ut6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + uzcVar2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        jpdVar = jpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (jpdVar == null || (uzcVar = jpdVar.set) == null || uzcVar.hash != uzcVar2.hash) {
                        ut6Var.P0(uzcVar2, false);
                    }
                    if (jpdVar == null || jpdVar.set == null) {
                        return;
                    }
                    pm.h3(new tq6(ut6Var, jpdVar, b3));
                    return;
                } catch (Throwable th) {
                    xc4.g(th, true);
                    return;
                }
            case 25:
                ut6 ut6Var2 = (ut6) this.b;
                rid ridVar = (rid) this.c;
                try {
                    ut6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    ut6Var2.getMessagesStorage().b.beginTransaction();
                    ut6Var2.getMessagesStorage().s1(ridVar.users, ridVar.chats, false, false);
                    SQLitePreparedStatement executeFast = ut6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i6 = 0; i6 < ridVar.categories.size(); i6++) {
                        b2d b2dVar = ridVar.categories.get(i6);
                        a2d a2dVar = b2dVar.category;
                        int i7 = a2dVar == a2d.c ? 1 : a2dVar == a2d.a ? 2 : a2dVar == a2d.b ? 3 : 0;
                        for (int i8 = 0; i8 < b2dVar.peers.size(); i8++) {
                            z1d z1dVar = b2dVar.peers.get(i8);
                            executeFast.requery();
                            executeFast.bindLong(1, n57.G1(z1dVar.peer));
                            executeFast.bindInteger(2, i7);
                            executeFast.bindDouble(3, z1dVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    ut6Var2.getMessagesStorage().b.commitTransaction();
                    pm.h3(new kt6(ut6Var2, (byte) 9));
                    return;
                } catch (Exception e7) {
                    xc4.g(e7, true);
                    return;
                }
            case 26:
                qt4 qt4Var = (qt4) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((ut6) qt4Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                return;
            case 27:
                xr xrVar = (xr) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((ut6) xrVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                jq7.e().k(jq7.d5, new Object[0]);
                return;
            case 28:
                gz6 gz6Var = (gz6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                gz6Var.getClass();
                runnable3.run();
                return;
            default:
                gz6 gz6Var2 = (gz6) this.b;
                ej8 ej8Var = (ej8) this.c;
                yz6 yz6Var = gz6Var2.h;
                gz6Var2.t = ej8Var;
                z54 z54Var = new z54(gz6Var2, ej8Var);
                ej8Var.y(z54Var);
                gz6Var2.u = z54Var;
                try {
                    yz6Var.l.s(0, ej8Var);
                } catch (RemoteException e8) {
                    dog.e("MediaSessionImpl", "Exception in using media1 API", e8);
                }
                ((ny6) yz6Var.p.b).a.setActive(true);
                gz6Var2.s = new aj8(ej8Var.U(), 0, ej8Var.R0(), ej8Var.Q0(), ej8Var.Q0(), 0, ej8Var.g(), ej8Var.x0(), ej8Var.F0(), ej8Var.B(), ej8Var.T0(), 0, ej8Var.m0(18) ? ej8Var.g0() : xu6.M, ej8Var.m0(22) ? ej8Var.D() : 1.0f, 1.0f, ej8Var.m0(21) ? ej8Var.F() : h10.i, 0, ej8Var.m0(28) ? ej8Var.h0() : t33.d, ej8Var.H(), ej8Var.m0(23) ? ej8Var.i() : 0, ej8Var.m0(23) && ej8Var.z0(), ej8Var.s(), 1, ej8Var.v0(), ej8Var.h(), ej8Var.j(), ej8Var.d(), ej8Var.U0(), ej8Var.O0(), ej8Var.X(), ej8Var.x(), ej8Var.m0(30) ? ej8Var.f0() : w8f.b, ej8Var.G0());
                gz6Var2.f(ej8Var.q());
                return;
        }
    }

    public /* synthetic */ hh6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
