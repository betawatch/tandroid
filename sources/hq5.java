// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class hq5 implements iwb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public hq5(iwb iwbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = iwbVar;
        a();
    }

    @Override // iwb
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return nwb.I.o();
            case 1:
                return true;
        }
    }

    @Override // iwb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                nwb.q(f, f2, i, i2);
                break;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar != null) {
                    iwbVar.c(f, f2, i, i2);
                    break;
                } else {
                    nwb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // iwb
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return nwb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.v3 : iwbVar.d();
        }
    }

    @Override // iwb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return nwb.U0(str);
            case 1:
                return ((g83) this.c).e(str);
            default:
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.U0(str) : iwbVar.e(str);
        }
    }

    @Override // iwb
    public final boolean f() {
        byte b = this.a;
        return bna.C0;
    }

    @Override // iwb
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return j(i);
            default:
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.x0(null, i, false) : iwbVar.g(i);
        }
    }

    @Override // iwb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.Q0(str) : iwbVar.getDrawable(str);
        }
    }

    @Override // iwb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.d1() : iwbVar.h();
        }
    }

    @Override // iwb
    public final iwb i() {
        byte b = this.a;
        return this;
    }

    @Override // iwb
    public final int j(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : nwb.v0(i);
            case 1:
                if (i == nwb.G8) {
                    return -14145495;
                }
                if (i != nwb.E8) {
                    if (i == nwb.h5) {
                        return -14737633;
                    }
                    if (i == nwb.j5) {
                        return -592138;
                    }
                    if (i == nwb.r5) {
                        return -8553091;
                    }
                    if (i == nwb.zf) {
                        return -16777216;
                    }
                    if (i == nwb.Cf) {
                        return -1610612736;
                    }
                    if (i == nwb.Ff || i == nwb.Jf || i == nwb.Ef) {
                        return -9539985;
                    }
                    if (i != nwb.G6) {
                        int i2 = nwb.Bi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == nwb.i6) {
                            return 536870911;
                        }
                        if (i != nwb.ui && i != nwb.ti && i != nwb.vi) {
                            if (i == nwb.wi) {
                                return 352321535;
                            }
                            if (i == nwb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == nwb.Af) {
                                return 780633991;
                            }
                            if (i == nwb.a7) {
                                return -15921907;
                            }
                            g83 g83Var = (g83) this.c;
                            return g83Var != null ? g83Var.j(i) : nwb.x0(null, i, false);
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
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.x0(null, i, false) : iwbVar.j(i);
        }
    }

    @Override // iwb
    public final void k(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar != null) {
                    iwbVar.k(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // iwb
    public final int l(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return j(i);
            default:
                iwb iwbVar = (iwb) this.c;
                return iwbVar == null ? nwb.x0(null, i, false) : iwbVar.l(i);
        }
    }

    public /* synthetic */ hq5() {
        this.a = (byte) 0;
    }

    public hq5(g83 g83Var) {
        this.a = (byte) 1;
        this.c = g83Var;
    }

    public void a() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
