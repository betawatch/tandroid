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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gc1(p03 p03Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = p03Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dl4 dl4Var;
        dl4 dl4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                p03 p03Var = (p03) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                r03 r03Var = p03Var.b;
                r03Var.i0 = false;
                r03Var.j0 = str;
                if (str == null) {
                    r03Var.j0 = "";
                }
                r03Var.k0 = z;
                r03Var.f(z2, true);
                break;
            case 2:
                hj4 hj4Var = (hj4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                kj4 kj4Var = hj4Var.d;
                if (z3) {
                    kj4Var.n.remove(str2);
                } else {
                    kj4Var.h.remove(str2);
                }
                zx5 zx5Var = hj4Var.d.I;
                if (zx5Var != null) {
                    Utilities.d.b(new ou1((Object) zx5Var, zx5Var.a, (Object) str2, z3, (byte) 6));
                }
                kj4 kj4Var2 = hj4Var.d;
                if (!z4) {
                    int i = kj4Var2.r - 1;
                    kj4Var2.r = i;
                    if (i < 1 && (dl4Var = (dl4) kj4Var2.e.poll()) != null) {
                        hj4Var.d.r++;
                        dl4Var.c();
                        break;
                    }
                } else {
                    int i2 = kj4Var2.s - 1;
                    kj4Var2.s = i2;
                    if (i2 < 1 && (dl4Var2 = (dl4) kj4Var2.f.poll()) != null) {
                        hj4Var.d.s++;
                        dl4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                yvc yvcVar = (yvc) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                ge5 ge5Var = cVar.c;
                if (ge5Var == null || !TextUtils.equals(ge5Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.F(z5, z6, false, new o((Object) cVar, (Object) yvcVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 4:
                e08 e08Var = (e08) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                pz7 pz7Var = e08Var.a;
                cm.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        d51.b0(pz7Var).k(false).j();
                        break;
                    } else {
                        d51.b0(pz7Var).i(on6.M0(2131749047, null)).j();
                        break;
                    }
                } else {
                    d51.b0(pz7Var).i(on6.M0(2131743187, null)).j();
                    break;
                }
            case 5:
                q6a q6aVar = (q6a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = q6aVar.w;
                if (!z11 && (nativeInstance = q6aVar.S) == nativeInstance2 && !z9 && !q6aVar.h) {
                    if (!z10) {
                        f21 f21Var = q6aVar.b0;
                        if (f21Var != null) {
                            f21Var.k();
                            q6aVar.b0 = null;
                        }
                        q6aVar.c0 = false;
                        break;
                    } else if (!z11 && nativeInstance != null && q6aVar.b0 == null) {
                        f21 f21Var2 = new f21(q6aVar.e, q6aVar.f, q6aVar.k(), q6aVar.S, new k6a(q6aVar, nativeInstance));
                        q6aVar.b0 = f21Var2;
                        f21Var2.b.post(new ytc((byte) 6, f21Var2, a.o()));
                        q6aVar.N();
                        f21 f21Var3 = q6aVar.b0;
                        Handler handler = f21Var3.b;
                        w11 w11Var = f21Var3.d;
                        Objects.requireNonNull(w11Var);
                        handler.post(new f11(w11Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                q9d q9dVar = (q9d) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((hsa) q9dVar.c).f(z12, z13);
                break;
        }
    }

    public /* synthetic */ gc1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ gc1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
