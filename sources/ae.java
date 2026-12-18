// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ae implements f6c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ae(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // f6c
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return j6c.I.o();
            case 3:
                return ((qj8) obj).W;
            case 4:
                return ((b9c) obj).f.a.a();
        }
    }

    @Override // f6c
    public final ColorFilter b() {
        byte b = this.a;
        return j6c.p3;
    }

    @Override // f6c
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return j6c.U0(str);
            case 3:
                return j6c.U0(str);
            case 4:
                return ((b9c) this.b).f.a.c(str);
        }
    }

    @Override // f6c
    public final vpa d() {
        switch (this.a) {
            case 4:
                g8c g8cVar = ((b9c) this.b).f.a;
                if (g8cVar == null) {
                    break;
                } else {
                    break;
                }
        }
        return j6c.X;
    }

    @Override // f6c
    public final boolean e() {
        byte b = this.a;
        return hwa.C0;
    }

    @Override // f6c
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ee) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((b9c) obj).f.a.i(i);
            default:
                return ((ksc) obj).I(i);
        }
    }

    @Override // f6c
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((b9c) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                qj8 qj8Var = (qj8) obj;
                if (str.equals("drawableMsgIn")) {
                    return qj8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return qj8Var.y;
                }
                f6c f6cVar = qj8Var.s;
                return f6cVar != null ? f6cVar.getDrawable(str) : j6c.P0(str);
            case 4:
                f9c f9cVar = ((b9c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return f9cVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return f9cVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return f9cVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return f9cVar.Z;
                }
                g8c g8cVar = f9cVar.a;
                return g8cVar != null ? g8cVar.getDrawable(str) : j6c.P0(str);
            default:
                return null;
        }
    }

    @Override // f6c
    public final f6c h() {
        byte b = this.a;
        return this;
    }

    @Override // f6c
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ee) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zw1) obj).getThemedColor(i);
            case 3:
                qj8 qj8Var = (qj8) obj;
                SparseIntArray sparseIntArray = qj8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                f6c f6cVar = qj8Var.s;
                return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
            case 4:
                return ((b9c) obj).f.a.i(i);
            default:
                return ((ksc) obj).I(i);
        }
    }

    @Override // f6c
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override // f6c
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ee) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((b9c) obj).f.a.k(i);
            default:
                return ((ksc) obj).I(i);
        }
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

    private final void q(int i, int i2) {
    }
}
