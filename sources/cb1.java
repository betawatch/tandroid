// default package

import android.os.Handler;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class cb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cb1(ry2 ry2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = ry2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hg4 hg4Var;
        hg4 hg4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                ry2 ry2Var = (ry2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                ty2 ty2Var = ry2Var.b;
                ty2Var.f0 = false;
                ty2Var.g0 = str;
                if (str == null) {
                    ty2Var.g0 = "";
                }
                ty2Var.h0 = z;
                ty2Var.f(z2, true);
                break;
            case 2:
                ne4 ne4Var = (ne4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                qe4 qe4Var = ne4Var.d;
                if (z3) {
                    qe4Var.n.remove(str2);
                } else {
                    qe4Var.h.remove(str2);
                }
                nq5 nq5Var = ne4Var.d.F;
                if (nq5Var != null) {
                    Utilities.d.b(new rt1((Object) nq5Var, nq5Var.a, (Object) str2, z3, (byte) 6));
                }
                qe4 qe4Var2 = ne4Var.d;
                if (!z4) {
                    int i = qe4Var2.r - 1;
                    qe4Var2.r = i;
                    if (i < 1 && (hg4Var = (hg4) qe4Var2.e.poll()) != null) {
                        ne4Var.d.r++;
                        hg4Var.c();
                        break;
                    }
                } else {
                    int i2 = qe4Var2.s - 1;
                    qe4Var2.s = i2;
                    if (i2 < 1 && (hg4Var2 = (hg4) qe4Var2.f.poll()) != null) {
                        ne4Var.d.s++;
                        hg4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                qic qicVar = (qic) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                e75 e75Var = cVar.c;
                if (e75Var == null || !TextUtils.equals(e75Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) qicVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    qicVar.a(null);
                    break;
                }
                break;
            case 4:
                gr7 gr7Var = (gr7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                xq7 xq7Var = gr7Var.a;
                pl.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        c41.b0(xq7Var).k(false).j();
                        break;
                    } else {
                        c41.b0(xq7Var).i(qf6.M0(2131749108, null)).j();
                        break;
                    }
                } else {
                    c41.b0(xq7Var).i(qf6.M0(2131743303, null)).j();
                    break;
                }
            case 5:
                nv9 nv9Var = (nv9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = nv9Var.w;
                if (!z11 && (nativeInstance = nv9Var.P) == nativeInstance2 && !z9 && !nv9Var.h) {
                    if (!z10) {
                        f11 f11Var = nv9Var.Y;
                        if (f11Var != null) {
                            f11Var.k();
                            nv9Var.Y = null;
                        }
                        nv9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && nv9Var.Y == null) {
                        f11 f11Var2 = new f11(nv9Var.e, nv9Var.f, nv9Var.k(), nv9Var.P, new gv9(nv9Var, nativeInstance));
                        nv9Var.Y = f11Var2;
                        f11Var2.b.post(new xgc((byte) 6, f11Var2, a.o()));
                        nv9Var.N();
                        f11 f11Var3 = nv9Var.Y;
                        Handler handler = f11Var3.b;
                        w01 w01Var = f11Var3.d;
                        Objects.requireNonNull(w01Var);
                        handler.post(new f01(w01Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                uuc uucVar = (uuc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((jpb) uucVar.c).e(z12, z13);
                break;
        }
    }

    public /* synthetic */ cb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ cb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
