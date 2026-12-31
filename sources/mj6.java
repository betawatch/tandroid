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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mj6(n17 n17Var, l07 l07Var, Runnable runnable) {
        this.a = (byte) 28;
        this.b = n17Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        kd7 kd7Var;
        boolean z;
        long U;
        long S;
        float f;
        float f2;
        MediaController mediaController;
        rzc rzcVar;
        NativeByteBuffer byteBufferValue;
        byte b = 10;
        byte b2 = 3;
        dpd dpdVar = null;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                nj6 nj6Var = (nj6) this.b;
                String str = (String) this.c;
                umc umcVar = nj6Var.n.current_algo;
                boolean z2 = umcVar instanceof vmc;
                byte[] c = z2 ? k8i.c(pm.k1(str), (vmc) umcVar) : null;
                kj6 kj6Var = new kj6(nj6Var, r6);
                if (z2) {
                    led ledVar = nj6Var.n;
                    t0c d = k8i.d(c, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
                    if (d == null) {
                        jxb jxbVar = new jxb();
                        jxbVar.text = "PASSWORD_HASH_INVALID";
                        kj6Var.run(null, jxbVar);
                        return;
                    } else {
                        j0e j0eVar = new j0e();
                        j0eVar.password = d;
                        i = ((e) nj6Var.H).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(j0eVar, kj6Var, 10);
                        return;
                    }
                }
                return;
            case 1:
                gk6 gk6Var = (gk6) this.b;
                egd egdVar = (egd) this.c;
                gk6Var.U.O1(false, false);
                pm.x1(gk6Var.U.fragmentView.findFocus());
                gk6Var.U.S1((fgd) egdVar, true);
                TLRPC.FileLocation fileLocation = gk6Var.T;
                if (fileLocation != null) {
                    Utilities.f.b(new mj6(gk6Var, fileLocation, r6));
                    return;
                }
                return;
            case 2:
                gk6 gk6Var2 = (gk6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i2 = ((e) gk6Var2.U).currentAccount;
                gg7 w1 = gg7.w1(i2);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(le4.B(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    w1.L2 = loa.l(sb, fileLocation2.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    return;
                }
                return;
            case 3:
                hk6 hk6Var = (hk6) this.b;
                jxb jxbVar2 = (jxb) this.c;
                tl6 tl6Var = hk6Var.K;
                tl6Var.O1(false, true);
                if (jxbVar2 != null) {
                    if (jxbVar2.text.equals("2FA_RECENT_CONFIRM")) {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131745643, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                        return;
                    }
                }
                if (hk6Var.r == null || hk6Var.s == null || hk6Var.w == null) {
                    tl6Var.a2(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", hk6Var.r);
                bundle.putString("phoneHash", hk6Var.s);
                bundle.putString("code", hk6Var.w);
                tl6Var.a2(5, true, bundle, false);
                return;
            case 4:
                ((yk6) this.b).y0.S1((fgd) ((TLObject) this.c), false);
                return;
            case 5:
                ((yk6) this.b).k0 = ((jxb) this.c).text;
                return;
            case 6:
                yk6 yk6Var = (yk6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = rf6.M0(2131752522, null);
                alertDialog$Builder.a.X = rf6.a0("CancelLinkSuccess", null, 2131752523, loa.m(new StringBuilder("+"), yk6Var.b, oc8.g()));
                alertDialog$Builder.j(rf6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new uk6(yk6Var, b2));
                alertDialog$Builder.o();
                return;
            case 7:
                yk6 yk6Var2 = (yk6) this.b;
                Runnable runnable = (Runnable) this.c;
                ik2 ik2Var = yk6Var2.f;
                int i3 = 0;
                while (true) {
                    vk2[] vk2VarArr = ik2Var.f;
                    if (i3 >= vk2VarArr.length) {
                        runnable.run();
                        ik2Var.e = false;
                        return;
                    } else {
                        vk2VarArr[i3].E(0.0f);
                        i3++;
                    }
                }
            case 8:
                ((ol3) this.b).a((String) this.c);
                return;
            case 9:
                sl6 sl6Var = (sl6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                tl6 tl6Var2 = sl6Var.n0;
                SharedPreferences g1 = gg7.g1();
                if (!g1.getBoolean("firstloginshow", true) && !tl6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    tl6Var2.i0++;
                    try {
                        tl6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        tl6Var2.V1();
                        return;
                    }
                }
                g1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var2.getParentActivity());
                int i4 = ave.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, ave.v0(null, i4, false), null);
                alertDialog$Builder2.m(i4, null);
                alertDialog$Builder2.j(rf6.M0(2131751694, "Continue"), null);
                String M0 = rf6.M0(2131754231, "AllowFillNumber");
                bf bfVar = alertDialog$Builder2.a;
                bfVar.X = M0;
                tl6Var2.n = tl6Var2.showDialog(bfVar, true, null);
                tl6Var2.g0 = true;
                return;
            case 10:
                sl6 sl6Var2 = (sl6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (sl6Var2.o()) {
                    bf bfVar2 = new bf(3, null, sl6Var2.getContext());
                    bfVar2.setOnCancelListener(new kt0(cancellationTokenSource, (byte) 12));
                    bfVar2.show();
                    sl6Var2.i0 = bfVar2;
                    return;
                }
                return;
            case 11:
                ((wl6) this.b).f0((bf) this.c);
                return;
            case 12:
                zn6 zn6Var = (zn6) this.b;
                jxb jxbVar3 = (jxb) this.c;
                zn6Var.g0 = false;
                if (jxbVar3 == null) {
                    un6 s0 = zn6Var.s0();
                    zn6Var.n0.clear();
                    zn6Var.u0(s0);
                    return;
                }
                return;
            case 13:
                ej4 ej4Var = (ej4) this.b;
                TLObject tLObject = (TLObject) this.c;
                zn6 zn6Var2 = (zn6) ej4Var.b;
                un6 s02 = zn6Var2.s0();
                zn6Var2.m0.add(0, (kxb) tLObject);
                lqb lqbVar = zn6Var2.d;
                if (lqbVar != null) {
                    lqbVar.invitesCount++;
                    zn6Var2.getMessagesStorage().C1(zn6Var2.d.invitesCount, zn6Var2.n);
                }
                zn6Var2.u0(s02);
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
                    qe4.g(e2, true);
                    return;
                }
            case 15:
                jq6 jq6Var = (jq6) this.b;
                if (!((boolean[]) this.c)[0] && (kd7Var = jq6Var.U) != null) {
                    kd7Var.run();
                }
                jq6Var.U = null;
                return;
            case 16:
                MediaController mediaController2 = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i5 = mediaController2.o0 + 1;
                    mediaController2.o0 = i5;
                    bof bofVar = mediaController2.n0;
                    if (bofVar != null) {
                        bofVar.l0();
                    }
                    bof bofVar2 = new bof(false, false);
                    mediaController2.n0 = bofVar2;
                    bofVar2.N = new pe(mediaController2, i5, b);
                    bofVar2.i0(Uri.fromFile(file3), "other");
                    mediaController2.n0.w0(3);
                    mediaController2.n0.g0();
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    bof bofVar3 = mediaController2.n0;
                    if (bofVar3 != null) {
                        bofVar3.l0();
                        mediaController2.n0 = null;
                        return;
                    }
                    return;
                }
            case 17:
                l5 l5Var = (l5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                le4.I(l5Var.a).a0(tL_document, null, 1, 1);
                return;
            case 18:
                bf bfVar3 = (bf) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    bfVar3.o((int) (f3.floatValue() * 100.0f));
                    return;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 19:
                MediaController mediaController3 = (MediaController) this.b;
                z77 z77Var = (z77) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController3.P(z77Var, true);
                return;
            case 20:
                qy2 qy2Var = (qy2) this.b;
                z77 z77Var2 = (z77) this.c;
                MediaController mediaController4 = (MediaController) qy2Var.c;
                bof bofVar4 = mediaController4.m0;
                if ((bofVar4 == null && mediaController4.I0 == null) || mediaController4.k0) {
                    return;
                }
                try {
                    bof bofVar5 = mediaController4.I0;
                    if (bofVar5 != null) {
                        U = bofVar5.U();
                        S = ((MediaController) qy2Var.c).I0.S();
                        if (S < 0 || U <= 0) {
                            return;
                        }
                        float f4 = U;
                        f2 = ((MediaController) qy2Var.c).I0.J() / f4;
                        f = S / f4;
                        if (f >= 1.0f) {
                            return;
                        }
                    } else {
                        U = bofVar4.U();
                        S = ((MediaController) qy2Var.c).m0.S();
                        float f5 = U >= 0 ? S / U : 0.0f;
                        float J = ((MediaController) qy2Var.c).m0.J() / U;
                        if (U == -9223372036854775807L || S < 0 || ((MediaController) qy2Var.c).x0 != 0.0f) {
                            return;
                        }
                        f = f5;
                        f2 = J;
                    }
                    mediaController = (MediaController) qy2Var.c;
                    z = true;
                } catch (Exception e5) {
                    e = e5;
                    z = true;
                }
                try {
                    z77Var2.j0 = (int) (U / 1000);
                    z77Var2.b0 = f;
                    z77Var2.i0 = (int) (S / 1000);
                    z77Var2.e0 = S;
                    z77Var2.f0 = U;
                    z77Var2.g0 = f2;
                    if (f >= 0.0f && mediaController.r0 != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        MediaController mediaController5 = (MediaController) qy2Var.c;
                        if (elapsedRealtime - mediaController5.s0 >= 1000) {
                            String str2 = mediaController5.r0;
                            mediaController5.s0 = SystemClock.elapsedRealtime();
                            Utilities.e.b(new sr6(str2, f, (byte) 0));
                        }
                    }
                    ws7.f(z77Var2.K1).k(ws7.g2, Integer.valueOf(z77Var2.j1()), Float.valueOf(f));
                    return;
                } catch (Exception e6) {
                    e = e6;
                    qe4.g(e, z);
                    return;
                }
            case 21:
                as6 as6Var = (as6) this.b;
                z77 z77Var3 = (z77) this.c;
                TLRPC.Document I0 = z77Var3.I0();
                TLRPC.Document document = z77Var3.o3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    as6Var.d.put(le4.t(null, I0), z77Var3);
                    le4.I(as6Var.a.a).a0(I0, z77Var3, 3, z77.h6(z77Var3.k) ? (byte) 2 : (byte) 0);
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
                vu6 vu6Var = (vu6) this.c;
                if (zArr[0]) {
                    return;
                }
                vu6Var.run();
                zArr[0] = true;
                return;
            case 24:
                cw6 cw6Var = (cw6) this.b;
                rzc rzcVar2 = (rzc) this.c;
                try {
                    SQLiteCursor queryFinalized = cw6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + rzcVar2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        dpdVar = dpd.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (dpdVar == null || (rzcVar = dpdVar.set) == null || rzcVar.hash != rzcVar2.hash) {
                        cw6Var.P0(rzcVar2, false);
                    }
                    if (dpdVar == null || dpdVar.set == null) {
                        return;
                    }
                    pm.h3(new xs6(cw6Var, dpdVar, b3));
                    return;
                } catch (Throwable th) {
                    qe4.g(th, true);
                    return;
                }
            case 25:
                cw6 cw6Var2 = (cw6) this.b;
                nid nidVar = (nid) this.c;
                try {
                    cw6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    cw6Var2.getMessagesStorage().b.beginTransaction();
                    cw6Var2.getMessagesStorage().s1(nidVar.users, nidVar.chats, false, false);
                    SQLitePreparedStatement executeFast = cw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i6 = 0; i6 < nidVar.categories.size(); i6++) {
                        x1d x1dVar = nidVar.categories.get(i6);
                        w1d w1dVar = x1dVar.category;
                        int i7 = w1dVar == w1d.c ? 1 : w1dVar == w1d.a ? 2 : w1dVar == w1d.b ? 3 : 0;
                        for (int i8 = 0; i8 < x1dVar.peers.size(); i8++) {
                            v1d v1dVar = x1dVar.peers.get(i8);
                            executeFast.requery();
                            executeFast.bindLong(1, z77.G1(v1dVar.peer));
                            executeFast.bindInteger(2, i7);
                            executeFast.bindDouble(3, v1dVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    cw6Var2.getMessagesStorage().b.commitTransaction();
                    pm.h3(new rv6(cw6Var2, (byte) 9));
                    return;
                } catch (Exception e7) {
                    qe4.g(e7, true);
                    return;
                }
            case 26:
                kv4 kv4Var = (kv4) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((cw6) kv4Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                return;
            case 27:
                xr xrVar = (xr) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((cw6) xrVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                ws7.e().k(ws7.d5, new Object[0]);
                return;
            case 28:
                n17 n17Var = (n17) this.b;
                Runnable runnable3 = (Runnable) this.c;
                n17Var.getClass();
                runnable3.run();
                return;
            default:
                n17 n17Var2 = (n17) this.b;
                yl8 yl8Var = (yl8) this.c;
                g27 g27Var = n17Var2.h;
                n17Var2.t = yl8Var;
                r74 r74Var = new r74(n17Var2, yl8Var);
                yl8Var.y(r74Var);
                n17Var2.u = r74Var;
                try {
                    g27Var.l.B(0, yl8Var);
                } catch (RemoteException e8) {
                    log.e("MediaSessionImpl", "Exception in using media1 API", e8);
                }
                ((u07) g27Var.p.b).a.setActive(true);
                n17Var2.s = new ul8(yl8Var.U(), 0, yl8Var.R0(), yl8Var.Q0(), yl8Var.Q0(), 0, yl8Var.j(), yl8Var.x0(), yl8Var.F0(), yl8Var.B(), yl8Var.T0(), 0, yl8Var.m0(18) ? yl8Var.g0() : ex6.M, yl8Var.m0(22) ? yl8Var.D() : 1.0f, 1.0f, yl8Var.m0(21) ? yl8Var.F() : i10.i, 0, yl8Var.m0(28) ? yl8Var.h0() : w43.d, yl8Var.H(), yl8Var.m0(23) ? yl8Var.l() : 0, yl8Var.m0(23) && yl8Var.z0(), yl8Var.s(), 1, yl8Var.v0(), yl8Var.h(), yl8Var.g(), yl8Var.d(), yl8Var.U0(), yl8Var.O0(), yl8Var.X(), yl8Var.x(), yl8Var.m0(30) ? yl8Var.f0() : t8f.b, yl8Var.G0());
                n17Var2.f(yl8Var.q());
                return;
        }
    }

    public /* synthetic */ mj6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
