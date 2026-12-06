// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ud implements nvb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ud(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nvb
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return svb.I.o();
            case 3:
                return ((wa8) obj).T;
            case 4:
                return ((fyb) obj).f.a.b();
        }
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                svb.q(f, f2, i, i2);
                break;
            case 4:
                kxb kxbVar = ((fyb) this.b).f.a;
                if (kxbVar == null) {
                    svb.q(f, f2, i, i2);
                    break;
                } else {
                    kxbVar.c(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // nvb
    public final ColorFilter d() {
        byte b = this.a;
        return svb.v3;
    }

    @Override // nvb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return svb.U0(str);
            case 3:
                return svb.U0(str);
            case 4:
                return ((fyb) this.b).f.a.e(str);
        }
    }

    @Override // nvb
    public final boolean f() {
        byte b = this.a;
        return fma.C0;
    }

    @Override // nvb
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wd) obj).h(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((fyb) obj).f.a.j(i);
            default:
                return ((hhc) obj).I(i);
        }
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                wa8 wa8Var = (wa8) obj;
                if (str.equals("drawableMsgIn")) {
                    return wa8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return wa8Var.y;
                }
                nvb nvbVar = wa8Var.s;
                return nvbVar != null ? nvbVar.getDrawable(str) : svb.Q0(str);
            case 4:
                jyb jybVar = ((fyb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return jybVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return jybVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return jybVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return jybVar.W;
                }
                kxb kxbVar = jybVar.a;
                return kxbVar != null ? kxbVar.getDrawable(str) : svb.Q0(str);
            default:
                return null;
        }
    }

    @Override // nvb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((fyb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override // nvb
    public final nvb i() {
        byte b = this.a;
        return this;
    }

    @Override // nvb
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wd) obj).h(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                wa8 wa8Var = (wa8) obj;
                SparseIntArray sparseIntArray = wa8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                nvb nvbVar = wa8Var.s;
                return nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
            case 4:
                return ((fyb) obj).f.a.j(i);
            default:
                return ((hhc) obj).I(i);
        }
    }

    @Override // nvb
    public final void k(int i, int i2) {
        byte b = this.a;
    }

    @Override // nvb
    public final int l(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wd) obj).h(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((fyb) obj).f.a.l(i);
            default:
                return ((hhc) obj).I(i);
        }
    }

    private final void a(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }

    private final void q(int i, int i2) {
    }
}
