// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ch8 ch8Var = ((dh8) frameLayout).a;
                if (ch8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((nj8) ch8Var).a;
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
                ((dh8) frameLayout).b.o();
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
                ((dh8) frameLayout).b.a.g(1, true);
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
                ch8 ch8Var = ((dh8) frameLayout).a;
                if (ch8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((nj8) ch8Var).a;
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
                ((dh8) frameLayout).b.k();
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
                dh8 dh8Var = (dh8) frameLayout;
                dh8Var.b.setRotation(f);
                ch8 ch8Var = dh8Var.a;
                if (ch8Var != null) {
                    ((nj8) ch8Var).b(false);
                    break;
                }
                break;
        }
    }
}
