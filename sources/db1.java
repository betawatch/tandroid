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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class db1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ db1(bx2 bx2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = bx2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eg4 eg4Var;
        eg4 eg4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                bx2 bx2Var = (bx2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                dx2 dx2Var = bx2Var.b;
                dx2Var.i0 = false;
                dx2Var.j0 = str;
                if (str == null) {
                    dx2Var.j0 = "";
                }
                dx2Var.k0 = z;
                dx2Var.f(z2, true);
                break;
            case 2:
                k44 k44Var = (k44) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                le4 le4Var = (le4) k44Var.e;
                if (z3) {
                    le4Var.n.remove(str2);
                } else {
                    le4Var.h.remove(str2);
                }
                pe peVar = ((le4) k44Var.e).I;
                if (peVar != null) {
                    Utilities.d.b(new vs1((Object) peVar, peVar.b, (Object) str2, z3, (byte) 6));
                }
                le4 le4Var2 = (le4) k44Var.e;
                if (!z4) {
                    int i = le4Var2.r - 1;
                    le4Var2.r = i;
                    if (i < 1 && (eg4Var = (eg4) le4Var2.e.poll()) != null) {
                        ((le4) k44Var.e).r++;
                        eg4Var.c();
                        break;
                    }
                } else {
                    int i2 = le4Var2.s - 1;
                    le4Var2.s = i2;
                    if (i2 < 1 && (eg4Var2 = (eg4) le4Var2.f.poll()) != null) {
                        ((le4) k44Var.e).s++;
                        eg4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                yjf yjfVar = (yjf) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                bcd bcdVar = (bcd) cVar.e;
                l85 l85Var = cVar.c;
                if (l85Var == null || !TextUtils.equals(l85Var.c, bcdVar.address) || !cVar.c.f(bcdVar.public_key)) {
                    cVar.H(z5, z6, false, new p((Object) cVar, (Object) yjfVar, (Object) bcdVar, (byte) 14));
                    break;
                } else {
                    yjfVar.a(null);
                    break;
                }
            case 4:
                sca scaVar = (sca) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                pm.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        scaVar.h().k(false).j();
                        break;
                    } else {
                        scaVar.h().i(rf6.M0(2131749004, null)).j();
                        break;
                    }
                } else {
                    scaVar.h().i(rf6.M0(2131743078, null)).j();
                    break;
                }
            case 5:
                iu9 iu9Var = (iu9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = iu9Var.w;
                if (!z11 && (nativeInstance = iu9Var.S) == nativeInstance2 && !z9 && !iu9Var.h) {
                    if (!z10) {
                        n11 n11Var = iu9Var.b0;
                        if (n11Var != null) {
                            n11Var.k();
                            iu9Var.b0 = null;
                        }
                        iu9Var.c0 = false;
                        break;
                    } else if (!z11 && nativeInstance != null && iu9Var.b0 == null) {
                        n11 n11Var2 = new n11(iu9Var.e, iu9Var.f, iu9Var.k(), iu9Var.S, new du9(iu9Var, nativeInstance));
                        iu9Var.b0 = n11Var2;
                        n11Var2.b.post(new yhf(n11Var2, a.o(), (byte) 6));
                        iu9Var.N();
                        n11 n11Var3 = iu9Var.b0;
                        Handler handler = n11Var3.b;
                        e11 e11Var = n11Var3.d;
                        Objects.requireNonNull(e11Var);
                        handler.post(new n01(e11Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                txf txfVar = (txf) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((k49) txfVar.c).z0(z12, z13);
                break;
        }
    }

    public /* synthetic */ db1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ db1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
