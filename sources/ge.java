// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ge implements wqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ge(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wqb
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return brb.I.o();
            case 3:
                return ((p68) obj).T;
            case 4:
                return ((otb) obj).f.a.a();
        }
    }

    @Override // wqb
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                brb.q(f, f2, i, i2);
                break;
            case 4:
                tsb tsbVar = ((otb) this.b).f.a;
                if (tsbVar == null) {
                    brb.q(f, f2, i, i2);
                    break;
                } else {
                    tsbVar.b(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // wqb
    public final ColorFilter c() {
        byte b = this.a;
        return brb.v3;
    }

    @Override // wqb
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return brb.T0(str);
            case 3:
                return brb.T0(str);
            case 4:
                return ((otb) this.b).f.a.d(str);
        }
    }

    @Override // wqb
    public final boolean e() {
        byte b = this.a;
        return rha.D0;
    }

    @Override // wqb
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ie) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((otb) obj).f.a.h(i);
            default:
                return ((ncc) obj).I(i);
        }
    }

    @Override // wqb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((otb) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // wqb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                p68 p68Var = (p68) obj;
                if (str.equals("drawableMsgIn")) {
                    return p68Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return p68Var.y;
                }
                wqb wqbVar = p68Var.s;
                return wqbVar != null ? wqbVar.getDrawable(str) : brb.P0(str);
            case 4:
                stb stbVar = ((otb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return stbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return stbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return stbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return stbVar.W;
                }
                tsb tsbVar = stbVar.a;
                return tsbVar != null ? tsbVar.getDrawable(str) : brb.P0(str);
            default:
                return null;
        }
    }

    @Override // wqb
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ie) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                p68 p68Var = (p68) obj;
                SparseIntArray sparseIntArray = p68Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                wqb wqbVar = p68Var.s;
                return wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false);
            case 4:
                return ((otb) obj).f.a.h(i);
            default:
                return ((ncc) obj).I(i);
        }
    }

    @Override // wqb
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // wqb
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ie) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((otb) obj).f.a.j(i);
            default:
                return ((ncc) obj).I(i);
        }
    }

    private final void k(int i, int i2) {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }
}
