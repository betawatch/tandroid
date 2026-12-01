// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class un5 implements atb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public un5(atb atbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = atbVar;
        a();
    }

    @Override // atb
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return etb.I.o();
            case 1:
                return true;
        }
    }

    @Override // atb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                etb.q(f, f2, i, i2);
                break;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar != null) {
                    atbVar.c(f, f2, i, i2);
                    break;
                } else {
                    etb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // atb
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return etb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.v3 : atbVar.d();
        }
    }

    @Override // atb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return etb.T0(str);
            case 1:
                return ((d73) this.c).e(str);
            default:
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.T0(str) : atbVar.e(str);
        }
    }

    @Override // atb
    public final boolean f() {
        byte b = this.a;
        return wja.D0;
    }

    @Override // atb
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.w0(null, i, false) : atbVar.g(i);
        }
    }

    @Override // atb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.P0(str) : atbVar.getDrawable(str);
        }
    }

    @Override // atb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.b1() : atbVar.h();
        }
    }

    @Override // atb
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : etb.u0(i);
            case 1:
                if (i == etb.G8) {
                    return -14145495;
                }
                if (i != etb.E8) {
                    if (i == etb.h5) {
                        return -14737633;
                    }
                    if (i == etb.j5) {
                        return -592138;
                    }
                    if (i == etb.r5) {
                        return -8553091;
                    }
                    if (i == etb.zf) {
                        return -16777216;
                    }
                    if (i == etb.Cf) {
                        return -1610612736;
                    }
                    if (i == etb.Ff || i == etb.Jf || i == etb.Ef) {
                        return -9539985;
                    }
                    if (i != etb.G6) {
                        int i2 = etb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == etb.i6) {
                            return 536870911;
                        }
                        if (i != etb.wi && i != etb.vi && i != etb.xi) {
                            if (i == etb.yi) {
                                return 352321535;
                            }
                            if (i == etb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == etb.Af) {
                                return 780633991;
                            }
                            if (i == etb.a7) {
                                return -15921907;
                            }
                            d73 d73Var = (d73) this.c;
                            return d73Var != null ? d73Var.i(i) : etb.w0(null, i, false);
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
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.w0(null, i, false) : atbVar.i(i);
        }
    }

    @Override // atb
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar != null) {
                    atbVar.j(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // atb
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                atb atbVar = (atb) this.c;
                return atbVar == null ? etb.w0(null, i, false) : atbVar.k(i);
        }
    }

    public /* synthetic */ un5() {
        this.a = (byte) 0;
    }

    public un5(d73 d73Var) {
        this.a = (byte) 1;
        this.c = d73Var;
    }

    public void a() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
