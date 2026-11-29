// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q43 implements z43 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ q43(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // z43
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s43 s43Var = (s43) frameLayout;
                s43Var.d.invalidate();
                return s43Var.f.j();
            case 1:
                x43 x43Var = (x43) frameLayout;
                x43Var.e.invalidate();
                return x43Var.h.j();
            default:
                sa8 sa8Var = ((ta8) frameLayout).a;
                if (sa8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dd8) sa8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.J();
        }
    }

    @Override // z43
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.o();
                break;
            case 1:
                ((x43) frameLayout).h.o();
                break;
            default:
                ((ta8) frameLayout).b.o();
                break;
        }
    }

    @Override // z43
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((x43) frameLayout).h.a.g(1, true);
                break;
            default:
                ((ta8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // z43
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s43 s43Var = (s43) frameLayout;
                p43 p43Var = s43Var.f;
                boolean m = p43Var.m(-90.0f);
                p43Var.i();
                s43Var.d.invalidate();
                return m;
            case 1:
                x43 x43Var = (x43) frameLayout;
                p43 p43Var2 = x43Var.h;
                boolean m2 = p43Var2.m(-90.0f);
                p43Var2.i();
                x43Var.e.invalidate();
                return m2;
            default:
                sa8 sa8Var = ((ta8) frameLayout).a;
                if (sa8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dd8) sa8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override // z43
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.k();
                break;
            case 1:
                ((x43) frameLayout).h.k();
                break;
            default:
                ((ta8) frameLayout).b.k();
                break;
        }
    }

    @Override // z43
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s43) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((x43) frameLayout).h.setRotation(f);
                break;
            default:
                ta8 ta8Var = (ta8) frameLayout;
                ta8Var.b.setRotation(f);
                sa8 sa8Var = ta8Var.a;
                if (sa8Var != null) {
                    ((dd8) sa8Var).b(false);
                    break;
                }
                break;
        }
    }
}
