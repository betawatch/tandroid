// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fd implements atb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // atb
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return etb.I.o();
            case 3:
                return ((r88) obj).T;
            case 4:
                return ((qvb) obj).f.a.b();
        }
    }

    @Override // atb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                etb.q(f, f2, i, i2);
                break;
            case 4:
                vub vubVar = ((qvb) this.b).f.a;
                if (vubVar == null) {
                    etb.q(f, f2, i, i2);
                    break;
                } else {
                    vubVar.c(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // atb
    public final ColorFilter d() {
        byte b = this.a;
        return etb.v3;
    }

    @Override // atb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return etb.T0(str);
            case 3:
                return etb.T0(str);
            case 4:
                return ((qvb) this.b).f.a.e(str);
        }
    }

    @Override // atb
    public final boolean f() {
        byte b = this.a;
        return wja.D0;
    }

    @Override // atb
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((hd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((ov1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((qvb) obj).f.a.i(i);
            default:
                return ((qec) obj).I(i);
        }
    }

    @Override // atb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                r88 r88Var = (r88) obj;
                if (str.equals("drawableMsgIn")) {
                    return r88Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return r88Var.y;
                }
                atb atbVar = r88Var.s;
                return atbVar != null ? atbVar.getDrawable(str) : etb.P0(str);
            case 4:
                uvb uvbVar = ((qvb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return uvbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return uvbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return uvbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return uvbVar.W;
                }
                vub vubVar = uvbVar.a;
                return vubVar != null ? vubVar.getDrawable(str) : etb.P0(str);
            default:
                return null;
        }
    }

    @Override // atb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((qvb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override // atb
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((hd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((ov1) obj).getThemedColor(i);
            case 3:
                r88 r88Var = (r88) obj;
                SparseIntArray sparseIntArray = r88Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                atb atbVar = r88Var.s;
                return atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
            case 4:
                return ((qvb) obj).f.a.i(i);
            default:
                return ((qec) obj).I(i);
        }
    }

    @Override // atb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // atb
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((hd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((ov1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((qvb) obj).f.a.k(i);
            default:
                return ((qec) obj).I(i);
        }
    }

    private final void a(int i, int i2) {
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
