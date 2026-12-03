// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class qo5 implements stb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public qo5(stb stbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = stbVar;
        a();
    }

    @Override // stb
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return wtb.I.o();
            case 1:
                return true;
        }
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                wtb.q(f, f2, i, i2);
                break;
            default:
                stb stbVar = (stb) this.c;
                if (stbVar != null) {
                    stbVar.c(f, f2, i, i2);
                    break;
                } else {
                    wtb.q(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // stb
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return wtb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter != null) {
                    return porterDuffColorFilter;
                }
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                this.b = porterDuffColorFilter2;
                return porterDuffColorFilter2;
            default:
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.v3 : stbVar.d();
        }
    }

    @Override // stb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return wtb.T0(str);
            case 1:
                return ((x73) this.c).e(str);
            default:
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.T0(str) : stbVar.e(str);
        }
    }

    @Override // stb
    public final boolean f() {
        byte b = this.a;
        return mka.C0;
    }

    @Override // stb
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.w0(null, i, false) : stbVar.g(i);
        }
    }

    @Override // stb
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.P0(str) : stbVar.getDrawable(str);
        }
    }

    @Override // stb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.b1() : stbVar.h();
        }
    }

    @Override // stb
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey >= 0 ? sparseIntArray.valueAt(indexOfKey) : wtb.u0(i);
            case 1:
                if (i == wtb.G8) {
                    return -14145495;
                }
                if (i != wtb.E8) {
                    if (i == wtb.h5) {
                        return -14737633;
                    }
                    if (i == wtb.j5) {
                        return -592138;
                    }
                    if (i == wtb.r5) {
                        return -8553091;
                    }
                    if (i == wtb.zf) {
                        return -16777216;
                    }
                    if (i == wtb.Cf) {
                        return -1610612736;
                    }
                    if (i == wtb.Ff || i == wtb.Jf || i == wtb.Ef) {
                        return -9539985;
                    }
                    if (i != wtb.G6) {
                        int i2 = wtb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == wtb.i6) {
                            return 536870911;
                        }
                        if (i != wtb.wi && i != wtb.vi && i != wtb.xi) {
                            if (i == wtb.yi) {
                                return 352321535;
                            }
                            if (i == wtb.Bf || i == i2) {
                                return -7895161;
                            }
                            if (i == wtb.Af) {
                                return 780633991;
                            }
                            if (i == wtb.a7) {
                                return -15921907;
                            }
                            x73 x73Var = (x73) this.c;
                            return x73Var != null ? x73Var.i(i) : wtb.w0(null, i, false);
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
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.w0(null, i, false) : stbVar.i(i);
        }
    }

    @Override // stb
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                stb stbVar = (stb) this.c;
                if (stbVar != null) {
                    stbVar.j(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // stb
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                stb stbVar = (stb) this.c;
                return stbVar == null ? wtb.w0(null, i, false) : stbVar.k(i);
        }
    }

    public /* synthetic */ qo5() {
        this.a = (byte) 0;
    }

    public qo5(x73 x73Var) {
        this.a = (byte) 1;
        this.c = x73Var;
    }

    public void a() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
