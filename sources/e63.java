// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e63 implements n63 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ e63(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // n63
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                g63 g63Var = (g63) frameLayout;
                g63Var.d.invalidate();
                return g63Var.f.j();
            case 1:
                l63 l63Var = (l63) frameLayout;
                l63Var.e.invalidate();
                return l63Var.h.j();
            default:
                zg8 zg8Var = ((ah8) frameLayout).a;
                if (zg8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((kj8) zg8Var).a;
                Drawable[] drawableArr = PhotoViewer.f9;
                return photoViewer.K();
        }
    }

    @Override // n63
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((g63) frameLayout).f.o();
                break;
            case 1:
                ((l63) frameLayout).h.o();
                break;
            default:
                ((ah8) frameLayout).b.o();
                break;
        }
    }

    @Override // n63
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((g63) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((l63) frameLayout).h.a.g(1, true);
                break;
            default:
                ((ah8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // n63
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                g63 g63Var = (g63) frameLayout;
                d63 d63Var = g63Var.f;
                boolean m = d63Var.m(-90.0f);
                d63Var.i();
                g63Var.d.invalidate();
                return m;
            case 1:
                l63 l63Var = (l63) frameLayout;
                d63 d63Var2 = l63Var.h;
                boolean m2 = d63Var2.m(-90.0f);
                d63Var2.i();
                l63Var.e.invalidate();
                return m2;
            default:
                zg8 zg8Var = ((ah8) frameLayout).a;
                if (zg8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((kj8) zg8Var).a;
                Drawable[] drawableArr = PhotoViewer.f9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // n63
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((g63) frameLayout).f.k();
                break;
            case 1:
                ((l63) frameLayout).h.k();
                break;
            default:
                ((ah8) frameLayout).b.k();
                break;
        }
    }

    @Override // n63
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((g63) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((l63) frameLayout).h.setRotation(f);
                break;
            default:
                ah8 ah8Var = (ah8) frameLayout;
                ah8Var.b.setRotation(f);
                zg8 zg8Var = ah8Var.a;
                if (zg8Var != null) {
                    ((kj8) zg8Var).b(false);
                    break;
                }
                break;
        }
    }
}
