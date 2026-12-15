// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class gr5 implements cyb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public gr5(cyb cybVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = cybVar;
        l();
    }

    @Override // cyb
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return gyb.I.o();
            case 1:
                return true;
        }
    }

    @Override // cyb
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return gyb.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.p3 : cybVar.b();
        }
    }

    @Override // cyb
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return gyb.U0(str);
            case 1:
                return ((s83) this.c).c(str);
            default:
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.U0(str) : cybVar.c(str);
        }
    }

    @Override // cyb
    public final yha d() {
        switch (this.a) {
            case 0:
                return gyb.X;
            case 1:
                return ((s83) this.c).d();
            default:
                return gyb.L0((cyb) this.c);
        }
    }

    @Override // cyb
    public final boolean e() {
        byte b = this.a;
        return joa.C0;
    }

    @Override // cyb
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.v0(null, i, false) : cybVar.f(i);
        }
    }

    @Override // cyb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.X.e() : cybVar.g();
        }
    }

    @Override // cyb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.P0(str) : cybVar.getDrawable(str);
        }
    }

    @Override // cyb
    public final cyb h() {
        byte b = this.a;
        return this;
    }

    @Override // cyb
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : gyb.t0(i);
            case 1:
                if (i == gyb.A8) {
                    return -14145495;
                }
                if (i != gyb.y8) {
                    if (i == gyb.b5) {
                        return -14737633;
                    }
                    if (i == gyb.d5) {
                        return -592138;
                    }
                    if (i == gyb.l5) {
                        return -8553091;
                    }
                    if (i == gyb.tf) {
                        return -16777216;
                    }
                    if (i == gyb.wf) {
                        return -1610612736;
                    }
                    if (i == gyb.zf || i == gyb.Df || i == gyb.yf) {
                        return -9539985;
                    }
                    if (i != gyb.A6) {
                        int i2 = gyb.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == gyb.c6) {
                            return 536870911;
                        }
                        if (i != gyb.oi && i != gyb.ni && i != gyb.pi) {
                            if (i == gyb.qi) {
                                return 352321535;
                            }
                            if (i == gyb.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == gyb.uf) {
                                return 780633991;
                            }
                            if (i == gyb.U6) {
                                return -15921907;
                            }
                            s83 s83Var = (s83) this.c;
                            return s83Var != null ? s83Var.i(i) : gyb.v0(null, i, false);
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
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.v0(null, i, false) : cybVar.i(i);
        }
    }

    @Override // cyb
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                cyb cybVar = (cyb) this.c;
                if (cybVar != null) {
                    cybVar.j(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // cyb
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                cyb cybVar = (cyb) this.c;
                return cybVar == null ? gyb.v0(null, i, false) : cybVar.k(i);
        }
    }

    public /* synthetic */ gr5() {
        this.a = (byte) 0;
    }

    public gr5(s83 s83Var) {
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
