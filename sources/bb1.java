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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bb1(qy2 qy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = qy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fg4 fg4Var;
        fg4 fg4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                qy2 qy2Var = (qy2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                sy2 sy2Var = qy2Var.b;
                sy2Var.f0 = false;
                sy2Var.g0 = str;
                if (str == null) {
                    sy2Var.g0 = "";
                }
                sy2Var.h0 = z;
                sy2Var.f(z2, true);
                break;
            case 2:
                me4 me4Var = (me4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                pe4 pe4Var = me4Var.d;
                if (z3) {
                    pe4Var.n.remove(str2);
                } else {
                    pe4Var.h.remove(str2);
                }
                lq5 lq5Var = me4Var.d.F;
                if (lq5Var != null) {
                    Utilities.d.c(new qt1((Object) lq5Var, lq5Var.a, (Object) str2, z3, (byte) 6));
                }
                pe4 pe4Var2 = me4Var.d;
                if (!z4) {
                    int i = pe4Var2.r - 1;
                    pe4Var2.r = i;
                    if (i < 1 && (fg4Var = (fg4) pe4Var2.e.poll()) != null) {
                        me4Var.d.r++;
                        fg4Var.c();
                        break;
                    }
                } else {
                    int i2 = pe4Var2.s - 1;
                    pe4Var2.s = i2;
                    if (i2 < 1 && (fg4Var2 = (fg4) pe4Var2.f.poll()) != null) {
                        me4Var.d.s++;
                        fg4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                pic picVar = (pic) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                c75 c75Var = cVar.c;
                if (c75Var == null || !TextUtils.equals(c75Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) picVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    picVar.a(null);
                    break;
                }
                break;
            case 4:
                fr7 fr7Var = (fr7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                wq7 wq7Var = fr7Var.a;
                ol.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        b41.b0(wq7Var).k(false).j();
                        break;
                    } else {
                        b41.b0(wq7Var).i(of6.M0(2131749108, null)).j();
                        break;
                    }
                } else {
                    b41.b0(wq7Var).i(of6.M0(2131743306, null)).j();
                    break;
                }
            case 5:
                mv9 mv9Var = (mv9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = mv9Var.w;
                if (!z11 && (nativeInstance = mv9Var.P) == nativeInstance2 && !z9 && !mv9Var.h) {
                    if (!z10) {
                        e11 e11Var = mv9Var.Y;
                        if (e11Var != null) {
                            e11Var.k();
                            mv9Var.Y = null;
                        }
                        mv9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && mv9Var.Y == null) {
                        e11 e11Var2 = new e11(mv9Var.e, mv9Var.f, mv9Var.k(), mv9Var.P, new fv9(mv9Var, nativeInstance));
                        mv9Var.Y = e11Var2;
                        e11Var2.b.post(new wgc((byte) 6, e11Var2, a.o()));
                        mv9Var.N();
                        e11 e11Var3 = mv9Var.Y;
                        Handler handler = e11Var3.b;
                        v01 v01Var = e11Var3.d;
                        Objects.requireNonNull(v01Var);
                        handler.post(new e01(v01Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                tuc tucVar = (tuc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((ipb) tucVar.c).e(z12, z13);
                break;
        }
    }

    public /* synthetic */ bb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ bb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
