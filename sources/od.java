// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class od implements hvb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hvb
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return lvb.I.o();
            case 3:
                return ((pa8) obj).T;
            case 4:
                return ((yxb) obj).f.a.b();
        }
    }

    @Override // hvb
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                lvb.q(f, f2, i, i2);
                break;
            case 4:
                dxb dxbVar = ((yxb) this.b).f.a;
                if (dxbVar == null) {
                    lvb.q(f, f2, i, i2);
                    break;
                } else {
                    dxbVar.c(f, f2, i, i2);
                    break;
                }
        }
    }

    @Override // hvb
    public final ColorFilter d() {
        byte b = this.a;
        return lvb.v3;
    }

    @Override // hvb
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return lvb.T0(str);
            case 3:
                return lvb.T0(str);
            case 4:
                return ((yxb) this.b).f.a.e(str);
        }
    }

    @Override // hvb
    public final boolean f() {
        byte b = this.a;
        return tla.C0;
    }

    @Override // hvb
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((qd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((yxb) obj).f.a.i(i);
            default:
                return ((ahc) obj).I(i);
        }
    }

    @Override // hvb
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                pa8 pa8Var = (pa8) obj;
                if (str.equals("drawableMsgIn")) {
                    return pa8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return pa8Var.y;
                }
                hvb hvbVar = pa8Var.s;
                return hvbVar != null ? hvbVar.getDrawable(str) : lvb.P0(str);
            case 4:
                cyb cybVar = ((yxb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return cybVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return cybVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return cybVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return cybVar.W;
                }
                dxb dxbVar = cybVar.a;
                return dxbVar != null ? dxbVar.getDrawable(str) : lvb.P0(str);
            default:
                return null;
        }
    }

    @Override // hvb
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((yxb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override // hvb
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((qd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                pa8 pa8Var = (pa8) obj;
                SparseIntArray sparseIntArray = pa8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                hvb hvbVar = pa8Var.s;
                return hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false);
            case 4:
                return ((yxb) obj).f.a.i(i);
            default:
                return ((ahc) obj).I(i);
        }
    }

    @Override // hvb
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // hvb
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((qd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((yxb) obj).f.a.k(i);
            default:
                return ((ahc) obj).I(i);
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
