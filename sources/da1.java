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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class da1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ da1(ex2 ex2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = ex2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pe4 pe4Var;
        pe4 pe4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                ex2 ex2Var = (ex2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                gx2 gx2Var = ex2Var.b;
                gx2Var.f0 = false;
                gx2Var.g0 = str;
                if (str == null) {
                    gx2Var.g0 = "";
                }
                gx2Var.h0 = z;
                gx2Var.f(z2, true);
                break;
            case 2:
                wc4 wc4Var = (wc4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                zc4 zc4Var = wc4Var.d;
                if (z3) {
                    zc4Var.n.remove(str2);
                } else {
                    zc4Var.h.remove(str2);
                }
                vo5 vo5Var = wc4Var.d.F;
                if (vo5Var != null) {
                    Utilities.d.c(new rs1((Object) vo5Var, vo5Var.a, (Object) str2, z3, (byte) 5));
                }
                zc4 zc4Var2 = wc4Var.d;
                if (!z4) {
                    int i = zc4Var2.r - 1;
                    zc4Var2.r = i;
                    if (i < 1 && (pe4Var = (pe4) zc4Var2.e.poll()) != null) {
                        wc4Var.d.r++;
                        pe4Var.c();
                        break;
                    }
                } else {
                    int i2 = zc4Var2.s - 1;
                    zc4Var2.s = i2;
                    if (i2 < 1 && (pe4Var2 = (pe4) zc4Var2.f.poll()) != null) {
                        wc4Var.d.s++;
                        pe4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                ngc ngcVar = (ngc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                l55 l55Var = cVar.c;
                if (l55Var == null || !TextUtils.equals(l55Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) ngcVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 4:
                np7 np7Var = (np7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                ep7 ep7Var = np7Var.a;
                hl.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        e31.b0(ep7Var).k(false).j();
                        break;
                    } else {
                        e31.b0(ep7Var).i(xd6.M0(2131749108, null)).j();
                        break;
                    }
                } else {
                    e31.b0(ep7Var).i(xd6.M0(2131743312, null)).j();
                    break;
                }
            case 5:
                ut9 ut9Var = (ut9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = ut9Var.w;
                if (!z11 && (nativeInstance = ut9Var.P) == nativeInstance2 && !z9 && !ut9Var.h) {
                    if (!z10) {
                        h01 h01Var = ut9Var.Y;
                        if (h01Var != null) {
                            h01Var.k();
                            ut9Var.Y = null;
                        }
                        ut9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && ut9Var.Y == null) {
                        h01 h01Var2 = new h01(ut9Var.e, ut9Var.f, ut9Var.k(), ut9Var.P, new nt9(ut9Var, nativeInstance));
                        ut9Var.Y = h01Var2;
                        h01Var2.b.post(new vec((byte) 6, h01Var2, a.o()));
                        ut9Var.N();
                        h01 h01Var3 = ut9Var.Y;
                        Handler handler = h01Var3.b;
                        yz0 yz0Var = h01Var3.d;
                        Objects.requireNonNull(yz0Var);
                        handler.post(new hz0(yz0Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                usc uscVar = (usc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((ylc) uscVar.c).d(z12, z13);
                break;
        }
    }

    public /* synthetic */ da1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ da1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
