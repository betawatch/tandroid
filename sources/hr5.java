// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class hr5 implements wie {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public hr5(wie wieVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = wieVar;
        k();
    }

    @Override // wie
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return aje.I.o();
            case 1:
                return true;
        }
    }

    @Override // wie
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return aje.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.p3 : wieVar.b();
        }
    }

    @Override // wie
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return aje.W0(str);
            case 1:
                return ((x73) this.c).c(str);
            default:
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.W0(str) : wieVar.c(str);
        }
    }

    @Override // wie
    public bha d() {
        switch (this.a) {
            case 0:
                return aje.X;
            case 1:
                return ((x73) this.c).d();
            default:
                return aje.M0((wie) this.c);
        }
    }

    @Override // wie
    public final boolean e() {
        byte b = this.a;
        return fna.B0;
    }

    @Override // wie
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.v0(null, i, false) : wieVar.f(i);
        }
    }

    @Override // wie
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.X.e() : wieVar.g();
        }
    }

    @Override // wie
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.R0(str) : wieVar.getDrawable(str);
        }
    }

    @Override // wie
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : aje.t0(i);
            case 1:
                if (i == aje.A8) {
                    return -14145495;
                }
                if (i != aje.y8) {
                    if (i == aje.b5) {
                        return -14737633;
                    }
                    if (i == aje.d5) {
                        return -592138;
                    }
                    if (i == aje.l5) {
                        return -8553091;
                    }
                    if (i == aje.tf) {
                        return -16777216;
                    }
                    if (i == aje.wf) {
                        return -1610612736;
                    }
                    if (i == aje.zf || i == aje.Df || i == aje.yf) {
                        return -9539985;
                    }
                    if (i != aje.A6) {
                        int i2 = aje.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == aje.c6) {
                            return 536870911;
                        }
                        if (i != aje.oi && i != aje.ni && i != aje.pi) {
                            if (i == aje.qi) {
                                return 352321535;
                            }
                            if (i == aje.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == aje.uf) {
                                return 780633991;
                            }
                            if (i == aje.U6) {
                                return -15921907;
                            }
                            x73 x73Var = (x73) this.c;
                            return x73Var != null ? x73Var.h(i) : aje.v0(null, i, false);
                        }
                    }
                }
                return -1;
            default:
                SparseIntArray sparseIntArray2 = (SparseIntArray) this.b;
                int indexOfKey2 = sparseIntArray2.indexOfKey(i);
                if (indexOfKey2 >= 0) {
                    return sparseIntArray2.valueAt(indexOfKey2);
                }
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.v0(null, i, false) : wieVar.h(i);
        }
    }

    @Override // wie
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                wie wieVar = (wie) this.c;
                if (wieVar != null) {
                    wieVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // wie
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                wie wieVar = (wie) this.c;
                return wieVar == null ? aje.v0(null, i, false) : wieVar.j(i);
        }
    }

    public /* synthetic */ hr5() {
        this.a = (byte) 0;
    }

    public hr5(x73 x73Var) {
        this.a = (byte) 1;
        this.c = x73Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
