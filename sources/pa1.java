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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class pa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pa1(xx2 xx2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = xx2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kf4 kf4Var;
        kf4 kf4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                xx2 xx2Var = (xx2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                zx2 zx2Var = xx2Var.b;
                zx2Var.f0 = false;
                zx2Var.g0 = str;
                if (str == null) {
                    zx2Var.g0 = "";
                }
                zx2Var.h0 = z;
                zx2Var.f(z2, true);
                break;
            case 2:
                rd4 rd4Var = (rd4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                ud4 ud4Var = rd4Var.d;
                if (z3) {
                    ud4Var.n.remove(str2);
                } else {
                    ud4Var.h.remove(str2);
                }
                rp5 rp5Var = rd4Var.d.F;
                if (rp5Var != null) {
                    Utilities.d.c(new dt1((Object) rp5Var, rp5Var.a, (Object) str2, z3, (byte) 6));
                }
                ud4 ud4Var2 = rd4Var.d;
                if (!z4) {
                    int i = ud4Var2.r - 1;
                    ud4Var2.r = i;
                    if (i < 1 && (kf4Var = (kf4) ud4Var2.e.poll()) != null) {
                        rd4Var.d.r++;
                        kf4Var.c();
                        break;
                    }
                } else {
                    int i2 = ud4Var2.s - 1;
                    ud4Var2.s = i2;
                    if (i2 < 1 && (kf4Var2 = (kf4) ud4Var2.f.poll()) != null) {
                        rd4Var.d.s++;
                        kf4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                vhc vhcVar = (vhc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                i65 i65Var = cVar.c;
                if (i65Var == null || !TextUtils.equals(i65Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new p((Object) cVar, (Object) vhcVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 4:
                qq7 qq7Var = (qq7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                hq7 hq7Var = qq7Var.a;
                gl.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        p31.b0(hq7Var).k(false).j();
                        break;
                    } else {
                        p31.b0(hq7Var).i(ue6.M0(2131749108, null)).j();
                        break;
                    }
                } else {
                    p31.b0(hq7Var).i(ue6.M0(2131743310, null)).j();
                    break;
                }
            case 5:
                xu9 xu9Var = (xu9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = xu9Var.w;
                if (!z11 && (nativeInstance = xu9Var.P) == nativeInstance2 && !z9 && !xu9Var.h) {
                    if (!z10) {
                        s01 s01Var = xu9Var.Y;
                        if (s01Var != null) {
                            s01Var.k();
                            xu9Var.Y = null;
                        }
                        xu9Var.Z = false;
                        break;
                    } else if (!z11 && nativeInstance != null && xu9Var.Y == null) {
                        s01 s01Var2 = new s01(xu9Var.e, xu9Var.f, xu9Var.k(), xu9Var.P, new qu9(xu9Var, nativeInstance));
                        xu9Var.Y = s01Var2;
                        s01Var2.b.post(new cgc((byte) 6, s01Var2, a.o()));
                        xu9Var.N();
                        s01 s01Var3 = xu9Var.Y;
                        Handler handler = s01Var3.b;
                        j01 j01Var = s01Var3.d;
                        Objects.requireNonNull(j01Var);
                        handler.post(new sz0(j01Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                ztc ztcVar = (ztc) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((qob) ztcVar.c).j(z12, z13);
                break;
        }
    }

    public /* synthetic */ pa1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ pa1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
