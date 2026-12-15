// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class br5 implements rxb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public br5(rxb rxbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = rxbVar;
        l();
    }

    @Override // rxb
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return vxb.I.o();
            case 1:
                return true;
        }
    }

    @Override // rxb
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return vxb.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.p3 : rxbVar.b();
        }
    }

    @Override // rxb
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return vxb.U0(str);
            case 1:
                return ((s83) this.c).c(str);
            default:
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.U0(str) : rxbVar.c(str);
        }
    }

    @Override // rxb
    public final sha d() {
        switch (this.a) {
            case 0:
                return vxb.X;
            case 1:
                return ((s83) this.c).d();
            default:
                return vxb.L0((rxb) this.c);
        }
    }

    @Override // rxb
    public final boolean e() {
        byte b = this.a;
        return doa.C0;
    }

    @Override // rxb
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.v0(null, i, false) : rxbVar.f(i);
        }
    }

    @Override // rxb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.X.e() : rxbVar.g();
        }
    }

    @Override // rxb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.P0(str) : rxbVar.getDrawable(str);
        }
    }

    @Override // rxb
    public final rxb h() {
        byte b = this.a;
        return this;
    }

    @Override // rxb
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : vxb.t0(i);
            case 1:
                if (i == vxb.A8) {
                    return -14145495;
                }
                if (i != vxb.y8) {
                    if (i == vxb.b5) {
                        return -14737633;
                    }
                    if (i == vxb.d5) {
                        return -592138;
                    }
                    if (i == vxb.l5) {
                        return -8553091;
                    }
                    if (i == vxb.tf) {
                        return -16777216;
                    }
                    if (i == vxb.wf) {
                        return -1610612736;
                    }
                    if (i == vxb.zf || i == vxb.Df || i == vxb.yf) {
                        return -9539985;
                    }
                    if (i != vxb.A6) {
                        int i2 = vxb.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == vxb.c6) {
                            return 536870911;
                        }
                        if (i != vxb.oi && i != vxb.ni && i != vxb.pi) {
                            if (i == vxb.qi) {
                                return 352321535;
                            }
                            if (i == vxb.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == vxb.uf) {
                                return 780633991;
                            }
                            if (i == vxb.U6) {
                                return -15921907;
                            }
                            s83 s83Var = (s83) this.c;
                            return s83Var != null ? s83Var.i(i) : vxb.v0(null, i, false);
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
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.v0(null, i, false) : rxbVar.i(i);
        }
    }

    @Override // rxb
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar != null) {
                    rxbVar.j(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // rxb
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                rxb rxbVar = (rxb) this.c;
                return rxbVar == null ? vxb.v0(null, i, false) : rxbVar.k(i);
        }
    }

    public /* synthetic */ br5() {
        this.a = (byte) 0;
    }

    public br5(s83 s83Var) {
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
