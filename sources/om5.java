// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class om5 implements wqb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public om5(wqb wqbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = wqbVar;
        k();
    }

    @Override // wqb
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return brb.I.o();
            case 1:
                return true;
        }
    }

    @Override // wqb
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                brb.q(f, f2, i, i2);
                break;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar != null) {
                    wqbVar.b(f, f2, i, i2);
                    break;
                } else {
                    brb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // wqb
    public final ColorFilter c() {
        switch (this.a) {
            case 0:
                return brb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.v3 : wqbVar.c();
        }
    }

    @Override // wqb
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
                return brb.T0(str);
            case 1:
                return ((f73) this.c).d(str);
            default:
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.T0(str) : wqbVar.d(str);
        }
    }

    @Override // wqb
    public final boolean e() {
        byte b = this.a;
        return rha.D0;
    }

    @Override // wqb
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.w0(null, i, false) : wqbVar.f(i);
        }
    }

    @Override // wqb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.b1() : wqbVar.g();
        }
    }

    @Override // wqb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.P0(str) : wqbVar.getDrawable(str);
        }
    }

    @Override // wqb
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : brb.u0(i);
            case 1:
                if (i == brb.G8) {
                    return -14145495;
                }
                if (i != brb.E8) {
                    if (i == brb.h5) {
                        return -14737633;
                    }
                    if (i == brb.j5) {
                        return -592138;
                    }
                    if (i == brb.r5) {
                        return -8553091;
                    }
                    if (i == brb.zf) {
                        return -16777216;
                    }
                    if (i == brb.Cf) {
                        return -1610612736;
                    }
                    if (i == brb.Ff || i == brb.Jf || i == brb.Ef) {
                        return -9539985;
                    }
                    if (i != brb.G6) {
                        int i2 = brb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == brb.i6) {
                            return 536870911;
                        }
                        if (i != brb.wi && i != brb.vi && i != brb.xi) {
                            if (i == brb.yi) {
                                return 352321535;
                            }
                            if (i == brb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == brb.Af) {
                                return 780633991;
                            }
                            if (i == brb.a7) {
                                return -15921907;
                            }
                            f73 f73Var = (f73) this.c;
                            return f73Var != null ? f73Var.h(i) : brb.w0(null, i, false);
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
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.w0(null, i, false) : wqbVar.h(i);
        }
    }

    @Override // wqb
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar != null) {
                    wqbVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // wqb
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                wqb wqbVar = (wqb) this.c;
                return wqbVar == null ? brb.w0(null, i, false) : wqbVar.j(i);
        }
    }

    public /* synthetic */ om5() {
        this.a = (byte) 0;
    }

    public om5(f73 f73Var) {
        this.a = (byte) 1;
        this.c = f73Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
