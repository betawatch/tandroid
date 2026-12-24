// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class fx5 implements h8c {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public fx5(h8c h8cVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = h8cVar;
        k();
    }

    @Override // h8c
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return l8c.I.o();
            case 1:
                return true;
        }
    }

    @Override // h8c
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return l8c.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.p3 : h8cVar.b();
        }
    }

    @Override // h8c
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return l8c.W0(str);
            case 1:
                return ((cb3) this.c).c(str);
            default:
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.W0(str) : h8cVar.c(str);
        }
    }

    @Override // h8c
    public final mra d() {
        switch (this.a) {
            case 0:
                return l8c.X;
            case 1:
                return ((cb3) this.c).d();
            default:
                return l8c.M0((h8c) this.c);
        }
    }

    @Override // h8c
    public final boolean e() {
        byte b = this.a;
        return yxa.B0;
    }

    @Override // h8c
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.v0(null, i, false) : h8cVar.f(i);
        }
    }

    @Override // h8c
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.X.e() : h8cVar.g();
        }
    }

    @Override // h8c
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.R0(str) : h8cVar.getDrawable(str);
        }
    }

    @Override // h8c
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : l8c.t0(i);
            case 1:
                if (i == l8c.A8) {
                    return -14145495;
                }
                if (i != l8c.y8) {
                    if (i == l8c.b5) {
                        return -14737633;
                    }
                    if (i == l8c.d5) {
                        return -592138;
                    }
                    if (i == l8c.l5) {
                        return -8553091;
                    }
                    if (i == l8c.tf) {
                        return -16777216;
                    }
                    if (i == l8c.wf) {
                        return -1610612736;
                    }
                    if (i == l8c.zf || i == l8c.Df || i == l8c.yf) {
                        return -9539985;
                    }
                    if (i != l8c.A6) {
                        int i2 = l8c.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == l8c.c6) {
                            return 536870911;
                        }
                        if (i != l8c.oi && i != l8c.ni && i != l8c.pi) {
                            if (i == l8c.qi) {
                                return 352321535;
                            }
                            if (i == l8c.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == l8c.uf) {
                                return 780633991;
                            }
                            if (i == l8c.U6) {
                                return -15921907;
                            }
                            cb3 cb3Var = (cb3) this.c;
                            return cb3Var != null ? cb3Var.h(i) : l8c.v0(null, i, false);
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
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.v0(null, i, false) : h8cVar.h(i);
        }
    }

    @Override // h8c
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                h8c h8cVar = (h8c) this.c;
                if (h8cVar != null) {
                    h8cVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // h8c
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                h8c h8cVar = (h8c) this.c;
                return h8cVar == null ? l8c.v0(null, i, false) : h8cVar.j(i);
        }
    }

    public /* synthetic */ fx5() {
        this.a = (byte) 0;
    }

    public fx5(cb3 cb3Var) {
        this.a = (byte) 1;
        this.c = cb3Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
