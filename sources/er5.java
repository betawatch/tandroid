// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class er5 implements ayb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public er5(ayb aybVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = aybVar;
        l();
    }

    @Override // ayb
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return eyb.I.o();
            case 1:
                return true;
        }
    }

    @Override // ayb
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return eyb.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.p3 : aybVar.b();
        }
    }

    @Override // ayb
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return eyb.U0(str);
            case 1:
                return ((s83) this.c).c(str);
            default:
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.U0(str) : aybVar.c(str);
        }
    }

    @Override // ayb
    public final wha d() {
        switch (this.a) {
            case 0:
                return eyb.X;
            case 1:
                return ((s83) this.c).d();
            default:
                return eyb.L0((ayb) this.c);
        }
    }

    @Override // ayb
    public final boolean e() {
        byte b = this.a;
        return hoa.C0;
    }

    @Override // ayb
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.v0(null, i, false) : aybVar.f(i);
        }
    }

    @Override // ayb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.X.e() : aybVar.g();
        }
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.P0(str) : aybVar.getDrawable(str);
        }
    }

    @Override // ayb
    public final ayb h() {
        byte b = this.a;
        return this;
    }

    @Override // ayb
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : eyb.t0(i);
            case 1:
                if (i == eyb.A8) {
                    return -14145495;
                }
                if (i != eyb.y8) {
                    if (i == eyb.b5) {
                        return -14737633;
                    }
                    if (i == eyb.d5) {
                        return -592138;
                    }
                    if (i == eyb.l5) {
                        return -8553091;
                    }
                    if (i == eyb.tf) {
                        return -16777216;
                    }
                    if (i == eyb.wf) {
                        return -1610612736;
                    }
                    if (i == eyb.zf || i == eyb.Df || i == eyb.yf) {
                        return -9539985;
                    }
                    if (i != eyb.A6) {
                        int i2 = eyb.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == eyb.c6) {
                            return 536870911;
                        }
                        if (i != eyb.oi && i != eyb.ni && i != eyb.pi) {
                            if (i == eyb.qi) {
                                return 352321535;
                            }
                            if (i == eyb.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == eyb.uf) {
                                return 780633991;
                            }
                            if (i == eyb.U6) {
                                return -15921907;
                            }
                            s83 s83Var = (s83) this.c;
                            return s83Var != null ? s83Var.i(i) : eyb.v0(null, i, false);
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
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.v0(null, i, false) : aybVar.i(i);
        }
    }

    @Override // ayb
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ayb aybVar = (ayb) this.c;
                if (aybVar != null) {
                    aybVar.j(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // ayb
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                ayb aybVar = (ayb) this.c;
                return aybVar == null ? eyb.v0(null, i, false) : aybVar.k(i);
        }
    }

    public /* synthetic */ er5() {
        this.a = (byte) 0;
    }

    public er5(s83 s83Var) {
        this.a = (byte) 1;
        this.c = s83Var;
    }

    public void l() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
