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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class mb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mb1(xy2 xy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = xy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xg4 xg4Var;
        xg4 xg4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                xy2 xy2Var = (xy2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                zy2 zy2Var = xy2Var.b;
                zy2Var.f0 = false;
                zy2Var.g0 = str;
                if (str == null) {
                    zy2Var.g0 = "";
                }
                zy2Var.h0 = z;
                zy2Var.f(z2, true);
                break;
            case 2:
                df4 df4Var = (df4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                gf4 gf4Var = df4Var.d;
                if (z3) {
                    gf4Var.n.remove(str2);
                } else {
                    gf4Var.h.remove(str2);
                }
                es5 es5Var = df4Var.d.F;
                if (es5Var != null) {
                    Utilities.d.b(new wt1((Object) es5Var, es5Var.a, (Object) str2, z3, (byte) 6));
                }
                gf4 gf4Var2 = df4Var.d;
                if (!z4) {
                    int i = gf4Var2.r - 1;
                    gf4Var2.r = i;
                    if (i < 1 && (xg4Var = (xg4) gf4Var2.e.poll()) != null) {
                        df4Var.d.r++;
                        xg4Var.c();
                        break;
                    }
                } else {
                    int i2 = gf4Var2.s - 1;
                    gf4Var2.s = i2;
                    if (i2 < 1 && (xg4Var2 = (xg4) gf4Var2.f.poll()) != null) {
                        df4Var.d.s++;
                        xg4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                xkc xkcVar = (xkc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                w85 w85Var = cVar.c;
                if (w85Var == null || !TextUtils.equals(w85Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) xkcVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 4:
                bt7 bt7Var = (bt7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                ms7 ms7Var = bt7Var.a;
                am.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        m41.b0(ms7Var).k(false).j();
                        break;
                    } else {
                        m41.b0(ms7Var).i(jh6.M0(2131749092, null)).j();
                        break;
                    }
                } else {
                    m41.b0(ms7Var).i(jh6.M0(2131743239, null)).j();
                    break;
                }
            case 5:
                tx9 tx9Var = (tx9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = tx9Var.w;
                if (!z11 && (nativeInstance = tx9Var.P) == nativeInstance2 && !z9 && !tx9Var.h) {
                    if (!z10) {
                        p11 p11Var = tx9Var.Y;
                        if (p11Var != null) {
                            p11Var.k();
                            tx9Var.Y = null;
                        }
                        tx9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && tx9Var.Y == null) {
                        p11 p11Var2 = new p11(tx9Var.e, tx9Var.f, tx9Var.k(), tx9Var.P, new lx9(tx9Var, nativeInstance));
                        tx9Var.Y = p11Var2;
                        p11Var2.b.post(new cjc((byte) 6, p11Var2, a.o()));
                        tx9Var.N();
                        p11 p11Var3 = tx9Var.Y;
                        Handler handler = p11Var3.b;
                        g11 g11Var = p11Var3.d;
                        Objects.requireNonNull(g11Var);
                        handler.post(new p01(g11Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                bxc bxcVar = (bxc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((sxa) bxcVar.c).i(z12, z13);
                break;
        }
    }

    public /* synthetic */ mb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ mb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
