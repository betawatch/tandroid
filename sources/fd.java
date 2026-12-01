// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fd implements ysb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ysb
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return ctb.I.o();
            case 3:
                return ((q88) obj).T;
            case 4:
                return ((ovb) obj).f.a.b();
        }
    }

    @Override // ysb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                ctb.q(f, f2, i, i2);
                break;
            case 4:
                tub tubVar = ((ovb) this.b).f.a;
                if (tubVar == null) {
                    ctb.q(f, f2, i, i2);
                    break;
                } else {
                    tubVar.c(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // ysb
    public final ColorFilter d() {
        byte b = this.a;
        return ctb.v3;
    }

    @Override // ysb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return ctb.T0(str);
            case 3:
                return ctb.T0(str);
            case 4:
                return ((ovb) this.b).f.a.e(str);
        }
    }

    @Override // ysb
    public final boolean f() {
        byte b = this.a;
        return vja.D0;
    }

    @Override // ysb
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
                return ((ovb) obj).f.a.i(i);
            default:
                return ((oec) obj).I(i);
        }
    }

    @Override // ysb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                q88 q88Var = (q88) obj;
                if (str.equals("drawableMsgIn")) {
                    return q88Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return q88Var.y;
                }
                ysb ysbVar = q88Var.s;
                return ysbVar != null ? ysbVar.getDrawable(str) : ctb.P0(str);
            case 4:
                svb svbVar = ((ovb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return svbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return svbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return svbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return svbVar.W;
                }
                tub tubVar = svbVar.a;
                return tubVar != null ? tubVar.getDrawable(str) : ctb.P0(str);
            default:
                return null;
        }
    }

    @Override // ysb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((ovb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override // ysb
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
                q88 q88Var = (q88) obj;
                SparseIntArray sparseIntArray = q88Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                ysb ysbVar = q88Var.s;
                return ysbVar != null ? ysbVar.i(i) : ctb.w0(null, i, false);
            case 4:
                return ((ovb) obj).f.a.i(i);
            default:
                return ((oec) obj).I(i);
        }
    }

    @Override // ysb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // ysb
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
                return ((ovb) obj).f.a.k(i);
            default:
                return ((oec) obj).I(i);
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
