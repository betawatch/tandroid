// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s33 implements b43 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ s33(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // b43
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u33 u33Var = (u33) frameLayout;
                u33Var.d.invalidate();
                return u33Var.f.j();
            case 1:
                z33 z33Var = (z33) frameLayout;
                z33Var.e.invalidate();
                return z33Var.h.j();
            default:
                ha8 ha8Var = ((ia8) frameLayout).a;
                if (ha8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((tc8) ha8Var).a;
                Drawable[] drawableArr = PhotoViewer.d9;
                return photoViewer.J();
        }
    }

    @Override // b43
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.o();
                break;
            case 1:
                ((z33) frameLayout).h.o();
                break;
            default:
                ((ia8) frameLayout).b.o();
                break;
        }
    }

    @Override // b43
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((z33) frameLayout).h.a.g(1, true);
                break;
            default:
                ((ia8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // b43
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u33 u33Var = (u33) frameLayout;
                r33 r33Var = u33Var.f;
                boolean m = r33Var.m(-90.0f);
                r33Var.i();
                u33Var.d.invalidate();
                return m;
            case 1:
                z33 z33Var = (z33) frameLayout;
                r33 r33Var2 = z33Var.h;
                boolean m2 = r33Var2.m(-90.0f);
                r33Var2.i();
                z33Var.e.invalidate();
                return m2;
            default:
                ha8 ha8Var = ((ia8) frameLayout).a;
                if (ha8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((tc8) ha8Var).a;
                Drawable[] drawableArr = PhotoViewer.d9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override // b43
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.k();
                break;
            case 1:
                ((z33) frameLayout).h.k();
                break;
            default:
                ((ia8) frameLayout).b.k();
                break;
        }
    }

    @Override // b43
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((u33) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((z33) frameLayout).h.setRotation(f);
                break;
            default:
                ia8 ia8Var = (ia8) frameLayout;
                ia8Var.b.setRotation(f);
                ha8 ha8Var = ia8Var.a;
                if (ha8Var != null) {
                    ((tc8) ha8Var).b(false);
                    break;
                }
                break;
        }
    }
}
