// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nd implements rtb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rtb
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return wtb.I.o();
            case 3:
                return ((g98) obj).T;
            case 4:
                return ((iwb) obj).f.a.b();
        }
    }

    @Override // rtb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                wtb.q(f, f2, i, i2);
                break;
            case 4:
                nvb nvbVar = ((iwb) this.b).f.a;
                if (nvbVar == null) {
                    wtb.q(f, f2, i, i2);
                    break;
                } else {
                    nvbVar.c(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // rtb
    public final ColorFilter d() {
        byte b = this.a;
        return wtb.v3;
    }

    @Override // rtb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return wtb.T0(str);
            case 3:
                return wtb.T0(str);
            case 4:
                return ((iwb) this.b).f.a.e(str);
        }
    }

    @Override // rtb
    public final boolean f() {
        byte b = this.a;
        return lka.C0;
    }

    @Override // rtb
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((iwb) obj).f.a.i(i);
            default:
                return ((kfc) obj).I(i);
        }
    }

    @Override // rtb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                g98 g98Var = (g98) obj;
                if (str.equals("drawableMsgIn")) {
                    return g98Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return g98Var.y;
                }
                rtb rtbVar = g98Var.s;
                return rtbVar != null ? rtbVar.getDrawable(str) : wtb.P0(str);
            case 4:
                mwb mwbVar = ((iwb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return mwbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return mwbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return mwbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return mwbVar.W;
                }
                nvb nvbVar = mwbVar.a;
                return nvbVar != null ? nvbVar.getDrawable(str) : wtb.P0(str);
            default:
                return null;
        }
    }

    @Override // rtb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((iwb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override // rtb
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                g98 g98Var = (g98) obj;
                SparseIntArray sparseIntArray = g98Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                rtb rtbVar = g98Var.s;
                return rtbVar != null ? rtbVar.i(i) : wtb.w0(null, i, false);
            case 4:
                return ((iwb) obj).f.a.i(i);
            default:
                return ((kfc) obj).I(i);
        }
    }

    @Override // rtb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // rtb
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((iwb) obj).f.a.k(i);
            default:
                return ((kfc) obj).I(i);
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
