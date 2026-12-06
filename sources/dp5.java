// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class dp5 implements nvb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public dp5(nvb nvbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = nvbVar;
        a();
    }

    @Override // nvb
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return svb.I.o();
            case 1:
                return true;
        }
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                svb.q(f, f2, i, i2);
                break;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar != null) {
                    nvbVar.c(f, f2, i, i2);
                    break;
                } else {
                    svb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // nvb
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return svb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.v3 : nvbVar.d();
        }
    }

    @Override // nvb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return svb.U0(str);
            case 1:
                return ((b83) this.c).e(str);
            default:
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.U0(str) : nvbVar.e(str);
        }
    }

    @Override // nvb
    public final boolean f() {
        byte b = this.a;
        return fma.C0;
    }

    @Override // nvb
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return j(i);
            default:
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.x0(null, i, false) : nvbVar.g(i);
        }
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.Q0(str) : nvbVar.getDrawable(str);
        }
    }

    @Override // nvb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.d1() : nvbVar.h();
        }
    }

    @Override // nvb
    public final nvb i() {
        byte b = this.a;
        return this;
    }

    @Override // nvb
    public final int j(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : svb.v0(i);
            case 1:
                if (i == svb.G8) {
                    return -14145495;
                }
                if (i != svb.E8) {
                    if (i == svb.h5) {
                        return -14737633;
                    }
                    if (i == svb.j5) {
                        return -592138;
                    }
                    if (i == svb.r5) {
                        return -8553091;
                    }
                    if (i == svb.zf) {
                        return -16777216;
                    }
                    if (i == svb.Cf) {
                        return -1610612736;
                    }
                    if (i == svb.Ff || i == svb.Jf || i == svb.Ef) {
                        return -9539985;
                    }
                    if (i != svb.G6) {
                        int i2 = svb.Bi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == svb.i6) {
                            return 536870911;
                        }
                        if (i != svb.ui && i != svb.ti && i != svb.vi) {
                            if (i == svb.wi) {
                                return 352321535;
                            }
                            if (i == svb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == svb.Af) {
                                return 780633991;
                            }
                            if (i == svb.a7) {
                                return -15921907;
                            }
                            b83 b83Var = (b83) this.c;
                            return b83Var != null ? b83Var.j(i) : svb.x0(null, i, false);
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
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.x0(null, i, false) : nvbVar.j(i);
        }
    }

    @Override // nvb
    public final void k(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar != null) {
                    nvbVar.k(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // nvb
    public final int l(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return j(i);
            default:
                nvb nvbVar = (nvb) this.c;
                return nvbVar == null ? svb.x0(null, i, false) : nvbVar.l(i);
        }
    }

    public /* synthetic */ dp5() {
        this.a = (byte) 0;
    }

    public dp5(b83 b83Var) {
        this.a = (byte) 1;
        this.c = b83Var;
    }

    public void a() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
