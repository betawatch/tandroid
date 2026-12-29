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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sb1(qy2 qy2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = qy2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ii4 ii4Var;
        ii4 ii4Var2;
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
                sy2Var.i0 = false;
                sy2Var.j0 = str;
                if (str == null) {
                    sy2Var.j0 = "";
                }
                sy2Var.k0 = z;
                sy2Var.f(z2, true);
                break;
            case 2:
                i64 i64Var = (i64) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                pg4 pg4Var = (pg4) i64Var.e;
                if (z3) {
                    pg4Var.n.remove(str2);
                } else {
                    pg4Var.h.remove(str2);
                }
                ne neVar = ((pg4) i64Var.e).I;
                if (neVar != null) {
                    Utilities.d.b(new tt1((Object) neVar, neVar.b, (Object) str2, z3, (byte) 6));
                }
                pg4 pg4Var2 = (pg4) i64Var.e;
                if (!z4) {
                    int i = pg4Var2.r - 1;
                    pg4Var2.r = i;
                    if (i < 1 && (ii4Var = (ii4) pg4Var2.e.poll()) != null) {
                        ((pg4) i64Var.e).r++;
                        ii4Var.c();
                        break;
                    }
                } else {
                    int i2 = pg4Var2.s - 1;
                    pg4Var2.s = i2;
                    if (i2 < 1 && (ii4Var2 = (ii4) pg4Var2.f.poll()) != null) {
                        ((pg4) i64Var.e).s++;
                        ii4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                ubf ubfVar = (ubf) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                v4d v4dVar = (v4d) cVar.e;
                fb5 fb5Var = cVar.c;
                if (fb5Var == null || !TextUtils.equals(fb5Var.c, v4dVar.address) || !cVar.c.f(v4dVar.public_key)) {
                    cVar.H(z5, z6, false, new p((Object) cVar, (Object) ubfVar, (Object) v4dVar, (byte) 14));
                    break;
                } else {
                    ubfVar.a(null);
                    break;
                }
            case 4:
                ov7 ov7Var = (ov7) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                nm.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        ov7Var.c().k(false).j();
                        break;
                    } else {
                        ov7Var.c().i(fj6.M0(2131749004, null)).j();
                        break;
                    }
                } else {
                    ov7Var.c().i(fj6.M0(2131743080, null)).j();
                    break;
                }
            case 5:
                g0a g0aVar = (g0a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = g0aVar.w;
                if (!z11 && (nativeInstance = g0aVar.S) == nativeInstance2 && !z9 && !g0aVar.h) {
                    if (!z10) {
                        y11 y11Var = g0aVar.b0;
                        if (y11Var != null) {
                            y11Var.k();
                            g0aVar.b0 = null;
                        }
                        g0aVar.c0 = false;
                        break;
                    } else if (!z11 && nativeInstance != null && g0aVar.b0 == null) {
                        y11 y11Var2 = new y11(g0aVar.e, g0aVar.f, g0aVar.k(), g0aVar.S, new b0a(g0aVar, nativeInstance));
                        g0aVar.b0 = y11Var2;
                        y11Var2.b.post(new s9f(y11Var2, a.o(), (byte) 6));
                        g0aVar.N();
                        y11 y11Var3 = g0aVar.b0;
                        Handler handler = y11Var3.b;
                        p11 p11Var = y11Var3.d;
                        Objects.requireNonNull(p11Var);
                        handler.post(new y01(p11Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                qpf qpfVar = (qpf) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((ul9) qpfVar.c).t(z12, z13);
                break;
        }
    }

    public /* synthetic */ sb1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ sb1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
