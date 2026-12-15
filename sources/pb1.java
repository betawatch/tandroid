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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class pb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pb1(kz2 kz2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = kz2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh4 oh4Var;
        oh4 oh4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                kz2 kz2Var = (kz2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                mz2 mz2Var = kz2Var.b;
                mz2Var.f0 = false;
                mz2Var.g0 = str;
                if (str == null) {
                    mz2Var.g0 = "";
                }
                mz2Var.h0 = z;
                mz2Var.f(z2, true);
                break;
            case 2:
                uf4 uf4Var = (uf4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                xf4 xf4Var = uf4Var.d;
                if (z3) {
                    xf4Var.n.remove(str2);
                } else {
                    xf4Var.h.remove(str2);
                }
                et5 et5Var = uf4Var.d.F;
                if (et5Var != null) {
                    Utilities.d.b(new wt1((Object) et5Var, et5Var.a, (Object) str2, z3, (byte) 6));
                }
                xf4 xf4Var2 = uf4Var.d;
                if (!z4) {
                    int i = xf4Var2.r - 1;
                    xf4Var2.r = i;
                    if (i < 1 && (oh4Var = (oh4) xf4Var2.e.poll()) != null) {
                        uf4Var.d.r++;
                        oh4Var.c();
                        break;
                    }
                } else {
                    int i2 = xf4Var2.s - 1;
                    xf4Var2.s = i2;
                    if (i2 < 1 && (oh4Var2 = (oh4) xf4Var2.f.poll()) != null) {
                        uf4Var.d.s++;
                        oh4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                cnc cncVar = (cnc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                s95 s95Var = cVar.c;
                if (s95Var == null || !TextUtils.equals(s95Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) cncVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    cncVar.a(null);
                    break;
                }
                break;
            case 4:
                eu7 eu7Var = (eu7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                pt7 pt7Var = eu7Var.a;
                bm.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        m41.b0(pt7Var).k(false).j();
                        break;
                    } else {
                        m41.b0(pt7Var).i(ki6.M0(2131749083, null)).j();
                        break;
                    }
                } else {
                    m41.b0(pt7Var).i(ki6.M0(2131743223, null)).j();
                    break;
                }
            case 5:
                ez9 ez9Var = (ez9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = ez9Var.w;
                if (!z11 && (nativeInstance = ez9Var.P) == nativeInstance2 && !z9 && !ez9Var.h) {
                    if (!z10) {
                        p11 p11Var = ez9Var.Y;
                        if (p11Var != null) {
                            p11Var.k();
                            ez9Var.Y = null;
                        }
                        ez9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && ez9Var.Y == null) {
                        p11 p11Var2 = new p11(ez9Var.e, ez9Var.f, ez9Var.k(), ez9Var.P, new yy9(ez9Var, nativeInstance));
                        ez9Var.Y = p11Var2;
                        p11Var2.b.post(new glc((byte) 6, p11Var2, a.o()));
                        ez9Var.N();
                        p11 p11Var3 = ez9Var.Y;
                        Handler handler = p11Var3.b;
                        g11 g11Var = p11Var3.d;
                        Objects.requireNonNull(g11Var);
                        handler.post(new p01(g11Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                hzc hzcVar = (hzc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((hza) hzcVar.c).j(z12, z13);
                break;
        }
    }

    public /* synthetic */ pb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ pb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
