// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class gq5 implements ewb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public gq5(ewb ewbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = ewbVar;
        a();
    }

    @Override // ewb
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return jwb.I.o();
            case 1:
                return true;
        }
    }

    @Override // ewb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                jwb.q(f, f2, i, i2);
                break;
            default:
                ewb ewbVar = (ewb) this.c;
                if (ewbVar != null) {
                    ewbVar.c(f, f2, i, i2);
                    break;
                } else {
                    jwb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // ewb
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return jwb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.v3 : ewbVar.d();
        }
    }

    @Override // ewb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return jwb.U0(str);
            case 1:
                return ((e83) this.c).e(str);
            default:
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.U0(str) : ewbVar.e(str);
        }
    }

    @Override // ewb
    public final boolean f() {
        byte b = this.a;
        return uma.C0;
    }

    @Override // ewb
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return j(i);
            default:
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.x0(null, i, false) : ewbVar.g(i);
        }
    }

    @Override // ewb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.Q0(str) : ewbVar.getDrawable(str);
        }
    }

    @Override // ewb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.d1() : ewbVar.h();
        }
    }

    @Override // ewb
    public final ewb i() {
        byte b = this.a;
        return this;
    }

    @Override // ewb
    public final int j(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : jwb.v0(i);
            case 1:
                if (i == jwb.G8) {
                    return -14145495;
                }
                if (i != jwb.E8) {
                    if (i == jwb.h5) {
                        return -14737633;
                    }
                    if (i == jwb.j5) {
                        return -592138;
                    }
                    if (i == jwb.r5) {
                        return -8553091;
                    }
                    if (i == jwb.zf) {
                        return -16777216;
                    }
                    if (i == jwb.Cf) {
                        return -1610612736;
                    }
                    if (i == jwb.Ff || i == jwb.Jf || i == jwb.Ef) {
                        return -9539985;
                    }
                    if (i != jwb.G6) {
                        int i2 = jwb.Bi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == jwb.i6) {
                            return 536870911;
                        }
                        if (i != jwb.ui && i != jwb.ti && i != jwb.vi) {
                            if (i == jwb.wi) {
                                return 352321535;
                            }
                            if (i == jwb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == jwb.Af) {
                                return 780633991;
                            }
                            if (i == jwb.a7) {
                                return -15921907;
                            }
                            e83 e83Var = (e83) this.c;
                            return e83Var != null ? e83Var.j(i) : jwb.x0(null, i, false);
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
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.x0(null, i, false) : ewbVar.j(i);
        }
    }

    @Override // ewb
    public final void k(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ewb ewbVar = (ewb) this.c;
                if (ewbVar != null) {
                    ewbVar.k(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // ewb
    public final int l(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return j(i);
            default:
                ewb ewbVar = (ewb) this.c;
                return ewbVar == null ? jwb.x0(null, i, false) : ewbVar.l(i);
        }
    }

    public /* synthetic */ gq5() {
        this.a = (byte) 0;
    }

    public gq5(e83 e83Var) {
        this.a = (byte) 1;
        this.c = e83Var;
    }

    public void a() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
