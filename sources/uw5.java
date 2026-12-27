// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class uw5 implements bqd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public uw5(bqd bqdVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = bqdVar;
        k();
    }

    @Override // bqd
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return fqd.I.o();
            case 1:
                return true;
        }
    }

    @Override // bqd
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return fqd.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.p3 : bqdVar.b();
        }
    }

    @Override // bqd
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return fqd.W0(str);
            case 1:
                return ((ta3) this.c).c(str);
            default:
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.W0(str) : bqdVar.c(str);
        }
    }

    @Override // bqd
    public fqa d() {
        switch (this.a) {
            case 0:
                return fqd.X;
            case 1:
                return ((ta3) this.c).d();
            default:
                return fqd.M0((bqd) this.c);
        }
    }

    @Override // bqd
    public final boolean e() {
        byte b = this.a;
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.v0(null, i, false) : bqdVar.f(i);
        }
    }

    @Override // bqd
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.X.e() : bqdVar.g();
        }
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.R0(str) : bqdVar.getDrawable(str);
        }
    }

    @Override // bqd
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : fqd.t0(i);
            case 1:
                if (i == fqd.A8) {
                    return -14145495;
                }
                if (i != fqd.y8) {
                    if (i == fqd.b5) {
                        return -14737633;
                    }
                    if (i == fqd.d5) {
                        return -592138;
                    }
                    if (i == fqd.l5) {
                        return -8553091;
                    }
                    if (i == fqd.tf) {
                        return -16777216;
                    }
                    if (i == fqd.wf) {
                        return -1610612736;
                    }
                    if (i == fqd.zf || i == fqd.Df || i == fqd.yf) {
                        return -9539985;
                    }
                    if (i != fqd.A6) {
                        int i2 = fqd.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == fqd.c6) {
                            return 536870911;
                        }
                        if (i != fqd.oi && i != fqd.ni && i != fqd.pi) {
                            if (i == fqd.qi) {
                                return 352321535;
                            }
                            if (i == fqd.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == fqd.uf) {
                                return 780633991;
                            }
                            if (i == fqd.U6) {
                                return -15921907;
                            }
                            ta3 ta3Var = (ta3) this.c;
                            return ta3Var != null ? ta3Var.h(i) : fqd.v0(null, i, false);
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
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.v0(null, i, false) : bqdVar.h(i);
        }
    }

    @Override // bqd
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                bqd bqdVar = (bqd) this.c;
                if (bqdVar != null) {
                    bqdVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // bqd
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                bqd bqdVar = (bqd) this.c;
                return bqdVar == null ? fqd.v0(null, i, false) : bqdVar.j(i);
        }
    }

    public /* synthetic */ uw5() {
        this.a = (byte) 0;
    }

    public uw5(ta3 ta3Var) {
        this.a = (byte) 1;
        this.c = ta3Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
