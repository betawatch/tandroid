// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gd implements trb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // trb
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return xrb.I.o();
            case 3:
                return ((n78) obj).T;
            case 4:
                return ((jub) obj).f.a.a();
        }
    }

    @Override // trb
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                xrb.q(f, f2, i, i2);
                break;
            case 4:
                otb otbVar = ((jub) this.b).f.a;
                if (otbVar == null) {
                    xrb.q(f, f2, i, i2);
                    break;
                } else {
                    otbVar.b(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // trb
    public final ColorFilter c() {
        byte b = this.a;
        return xrb.v3;
    }

    @Override // trb
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return xrb.T0(str);
            case 3:
                return xrb.T0(str);
            case 4:
                return ((jub) this.b).f.a.d(str);
        }
    }

    @Override // trb
    public final boolean e() {
        byte b = this.a;
        return qia.D0;
    }

    @Override // trb
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((id) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((jub) obj).f.a.h(i);
            default:
                return ((jdc) obj).I(i);
        }
    }

    @Override // trb
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((jub) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // trb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                n78 n78Var = (n78) obj;
                if (str.equals("drawableMsgIn")) {
                    return n78Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return n78Var.y;
                }
                trb trbVar = n78Var.s;
                return trbVar != null ? trbVar.getDrawable(str) : xrb.P0(str);
            case 4:
                nub nubVar = ((jub) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return nubVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return nubVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return nubVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return nubVar.W;
                }
                otb otbVar = nubVar.a;
                return otbVar != null ? otbVar.getDrawable(str) : xrb.P0(str);
            default:
                return null;
        }
    }

    @Override // trb
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((id) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                n78 n78Var = (n78) obj;
                SparseIntArray sparseIntArray = n78Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                trb trbVar = n78Var.s;
                return trbVar != null ? trbVar.h(i) : xrb.w0(null, i, false);
            case 4:
                return ((jub) obj).f.a.h(i);
            default:
                return ((jdc) obj).I(i);
        }
    }

    @Override // trb
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // trb
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((id) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((jub) obj).f.a.j(i);
            default:
                return ((jdc) obj).I(i);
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
