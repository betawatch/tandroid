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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hb1(vy2 vy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = vy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ug4 ug4Var;
        ug4 ug4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                vy2 vy2Var = (vy2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                xy2 xy2Var = vy2Var.b;
                xy2Var.f0 = false;
                xy2Var.g0 = str;
                if (str == null) {
                    xy2Var.g0 = "";
                }
                xy2Var.h0 = z;
                xy2Var.f(z2, true);
                break;
            case 2:
                af4 af4Var = (af4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                df4 df4Var = af4Var.d;
                if (z3) {
                    df4Var.n.remove(str2);
                } else {
                    df4Var.h.remove(str2);
                }
                br5 br5Var = af4Var.d.F;
                if (br5Var != null) {
                    Utilities.d.b(new vt1((Object) br5Var, br5Var.a, (Object) str2, z3, (byte) 6));
                }
                df4 df4Var2 = af4Var.d;
                if (!z4) {
                    int i = df4Var2.r - 1;
                    df4Var2.r = i;
                    if (i < 1 && (ug4Var = (ug4) df4Var2.e.poll()) != null) {
                        af4Var.d.r++;
                        ug4Var.c();
                        break;
                    }
                } else {
                    int i2 = df4Var2.s - 1;
                    df4Var2.s = i2;
                    if (i2 < 1 && (ug4Var2 = (ug4) df4Var2.f.poll()) != null) {
                        af4Var.d.s++;
                        ug4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                mkc mkcVar = (mkc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                s75 s75Var = cVar.c;
                if (s75Var == null || !TextUtils.equals(s75Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) mkcVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    mkcVar.a(null);
                    break;
                }
                break;
            case 4:
                hs7 hs7Var = (hs7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                rr7 rr7Var = hs7Var.a;
                ul.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        h41.b0(rr7Var).k(false).j();
                        break;
                    } else {
                        h41.b0(rr7Var).i(fg6.M0(2131749109, null)).j();
                        break;
                    }
                } else {
                    h41.b0(rr7Var).i(fg6.M0(2131743262, null)).j();
                    break;
                }
            case 5:
                fx9 fx9Var = (fx9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = fx9Var.w;
                if (!z11 && (nativeInstance = fx9Var.P) == nativeInstance2 && !z9 && !fx9Var.h) {
                    if (!z10) {
                        k11 k11Var = fx9Var.Y;
                        if (k11Var != null) {
                            k11Var.k();
                            fx9Var.Y = null;
                        }
                        fx9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && fx9Var.Y == null) {
                        k11 k11Var2 = new k11(fx9Var.e, fx9Var.f, fx9Var.k(), fx9Var.P, new yw9(fx9Var, nativeInstance));
                        fx9Var.Y = k11Var2;
                        k11Var2.b.post(new tic((byte) 6, k11Var2, a.o()));
                        fx9Var.N();
                        k11 k11Var3 = fx9Var.Y;
                        Handler handler = k11Var3.b;
                        b11 b11Var = k11Var3.d;
                        Objects.requireNonNull(b11Var);
                        handler.post(new k01(b11Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                qwc qwcVar = (qwc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((cxa) qwcVar.c).i(z12, z13);
                break;
        }
    }

    public /* synthetic */ hb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ hb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
