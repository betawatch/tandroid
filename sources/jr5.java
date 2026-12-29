// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class jr5 implements ule {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public jr5(ule uleVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = uleVar;
        k();
    }

    @Override // ule
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return yle.I.o();
            case 1:
                return true;
        }
    }

    @Override // ule
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return yle.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.p3 : uleVar.b();
        }
    }

    @Override // ule
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return yle.W0(str);
            case 1:
                return ((y73) this.c).c(str);
            default:
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.W0(str) : uleVar.c(str);
        }
    }

    @Override // ule
    public via d() {
        switch (this.a) {
            case 0:
                return yle.X;
            case 1:
                return ((y73) this.c).d();
            default:
                return yle.M0((ule) this.c);
        }
    }

    @Override // ule
    public final boolean e() {
        byte b = this.a;
        return apa.B0;
    }

    @Override // ule
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.v0(null, i, false) : uleVar.f(i);
        }
    }

    @Override // ule
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.X.e() : uleVar.g();
        }
    }

    @Override // ule
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.R0(str) : uleVar.getDrawable(str);
        }
    }

    @Override // ule
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : yle.t0(i);
            case 1:
                if (i == yle.A8) {
                    return -14145495;
                }
                if (i != yle.y8) {
                    if (i == yle.b5) {
                        return -14737633;
                    }
                    if (i == yle.d5) {
                        return -592138;
                    }
                    if (i == yle.l5) {
                        return -8553091;
                    }
                    if (i == yle.tf) {
                        return -16777216;
                    }
                    if (i == yle.wf) {
                        return -1610612736;
                    }
                    if (i == yle.zf || i == yle.Df || i == yle.yf) {
                        return -9539985;
                    }
                    if (i != yle.A6) {
                        int i2 = yle.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == yle.c6) {
                            return 536870911;
                        }
                        if (i != yle.oi && i != yle.ni && i != yle.pi) {
                            if (i == yle.qi) {
                                return 352321535;
                            }
                            if (i == yle.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == yle.uf) {
                                return 780633991;
                            }
                            if (i == yle.U6) {
                                return -15921907;
                            }
                            y73 y73Var = (y73) this.c;
                            return y73Var != null ? y73Var.h(i) : yle.v0(null, i, false);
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
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.v0(null, i, false) : uleVar.h(i);
        }
    }

    @Override // ule
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ule uleVar = (ule) this.c;
                if (uleVar != null) {
                    uleVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // ule
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                ule uleVar = (ule) this.c;
                return uleVar == null ? yle.v0(null, i, false) : uleVar.j(i);
        }
    }

    public /* synthetic */ jr5() {
        this.a = (byte) 0;
    }

    public jr5(y73 y73Var) {
        this.a = (byte) 1;
        this.c = y73Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
