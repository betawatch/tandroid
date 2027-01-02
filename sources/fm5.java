// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class fm5 implements ave {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public fm5(ave aveVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = aveVar;
        k();
    }

    @Override // ave
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return eve.I.o();
            case 1:
                return true;
        }
    }

    @Override // ave
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return eve.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.p3 : aveVar.b();
        }
    }

    @Override // ave
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return eve.W0(str);
            case 1:
                return ((e53) this.c).c(str);
            default:
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.W0(str) : aveVar.c(str);
        }
    }

    @Override // ave
    public b8a d() {
        switch (this.a) {
            case 0:
                return eve.X;
            case 1:
                return ((e53) this.c).d();
            default:
                return eve.M0((ave) this.c);
        }
    }

    @Override // ave
    public final boolean e() {
        byte b = this.a;
        return yda.B0;
    }

    @Override // ave
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.v0(null, i, false) : aveVar.f(i);
        }
    }

    @Override // ave
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.X.e() : aveVar.g();
        }
    }

    @Override // ave
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.R0(str) : aveVar.getDrawable(str);
        }
    }

    @Override // ave
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : eve.t0(i);
            case 1:
                if (i == eve.A8) {
                    return -14145495;
                }
                if (i != eve.y8) {
                    if (i == eve.b5) {
                        return -14737633;
                    }
                    if (i == eve.d5) {
                        return -592138;
                    }
                    if (i == eve.l5) {
                        return -8553091;
                    }
                    if (i == eve.tf) {
                        return -16777216;
                    }
                    if (i == eve.wf) {
                        return -1610612736;
                    }
                    if (i == eve.zf || i == eve.Df || i == eve.yf) {
                        return -9539985;
                    }
                    if (i != eve.A6) {
                        int i2 = eve.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == eve.c6) {
                            return 536870911;
                        }
                        if (i != eve.oi && i != eve.ni && i != eve.pi) {
                            if (i == eve.qi) {
                                return 352321535;
                            }
                            if (i == eve.vf || i == i2) {
                                return -7895161;
                            }
                            if (i == eve.uf) {
                                return 780633991;
                            }
                            if (i == eve.U6) {
                                return -15921907;
                            }
                            e53 e53Var = (e53) this.c;
                            return e53Var != null ? e53Var.h(i) : eve.v0(null, i, false);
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
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.v0(null, i, false) : aveVar.h(i);
        }
    }

    @Override // ave
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ave aveVar = (ave) this.c;
                if (aveVar != null) {
                    aveVar.i(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // ave
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                ave aveVar = (ave) this.c;
                return aveVar == null ? eve.v0(null, i, false) : aveVar.j(i);
        }
    }

    public /* synthetic */ fm5() {
        this.a = (byte) 0;
    }

    public fm5(e53 e53Var) {
        this.a = (byte) 1;
        this.c = e53Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
