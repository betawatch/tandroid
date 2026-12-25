// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class af implements z6c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ af(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z6c
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return d7c.I.o();
            case 3:
                return ((ck8) obj).W;
            case 4:
                return ((u9c) obj).f.a.a();
        }
    }

    @Override // z6c
    public final ColorFilter b() {
        byte b = this.a;
        return d7c.p3;
    }

    @Override // z6c
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return d7c.W0(str);
            case 3:
                return d7c.W0(str);
            case 4:
                return ((u9c) this.b).f.a.c(str);
        }
    }

    @Override // z6c
    public final mqa d() {
        switch (this.a) {
            case 4:
                z8c z8cVar = ((u9c) this.b).f.a;
                if (z8cVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return d7c.X;
    }

    @Override // z6c
    public final boolean e() {
        byte b = this.a;
        return xwa.B0;
    }

    @Override // z6c
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ef) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((wx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((u9c) obj).f.a.h(i);
            default:
                return ((jtc) obj).I(i);
        }
    }

    @Override // z6c
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((u9c) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // z6c
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                ck8 ck8Var = (ck8) obj;
                if (str.equals("drawableMsgIn")) {
                    return ck8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return ck8Var.y;
                }
                z6c z6cVar = ck8Var.s;
                return z6cVar != null ? z6cVar.getDrawable(str) : d7c.R0(str);
            case 4:
                y9c y9cVar = ((u9c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return y9cVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return y9cVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return y9cVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return y9cVar.Z;
                }
                z8c z8cVar = y9cVar.a;
                return z8cVar != null ? z8cVar.getDrawable(str) : d7c.R0(str);
            default:
                return null;
        }
    }

    @Override // z6c
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ef) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((wx1) obj).getThemedColor(i);
            case 3:
                ck8 ck8Var = (ck8) obj;
                SparseIntArray sparseIntArray = ck8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                z6c z6cVar = ck8Var.s;
                return z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
            case 4:
                return ((u9c) obj).f.a.h(i);
            default:
                return ((jtc) obj).I(i);
        }
    }

    @Override // z6c
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override // z6c
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ef) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((wx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((u9c) obj).f.a.j(i);
            default:
                return ((jtc) obj).I(i);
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
