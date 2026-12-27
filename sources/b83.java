// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class b83 implements k83 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ b83(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // k83
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                d83 d83Var = (d83) frameLayout;
                d83Var.d.invalidate();
                return d83Var.f.j();
            case 1:
                i83 i83Var = (i83) frameLayout;
                i83Var.e.invalidate();
                return i83Var.h.j();
            default:
                ao8 ao8Var = ((bo8) frameLayout).a;
                if (ao8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((mq8) ao8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.J();
        }
    }

    @Override // k83
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((d83) frameLayout).f.o();
                break;
            case 1:
                ((i83) frameLayout).h.o();
                break;
            default:
                ((bo8) frameLayout).b.o();
                break;
        }
    }

    @Override // k83
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((d83) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((i83) frameLayout).h.a.g(1, true);
                break;
            default:
                ((bo8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // k83
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                d83 d83Var = (d83) frameLayout;
                a83 a83Var = d83Var.f;
                boolean m = a83Var.m(-90.0f);
                a83Var.i();
                d83Var.d.invalidate();
                return m;
            case 1:
                i83 i83Var = (i83) frameLayout;
                a83 a83Var2 = i83Var.h;
                boolean m2 = a83Var2.m(-90.0f);
                a83Var2.i();
                i83Var.e.invalidate();
                return m2;
            default:
                ao8 ao8Var = ((bo8) frameLayout).a;
                if (ao8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((mq8) ao8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override // k83
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((d83) frameLayout).f.k();
                break;
            case 1:
                ((i83) frameLayout).h.k();
                break;
            default:
                ((bo8) frameLayout).b.k();
                break;
        }
    }

    @Override // k83
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((d83) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((i83) frameLayout).h.setRotation(f);
                break;
            default:
                bo8 bo8Var = (bo8) frameLayout;
                bo8Var.b.setRotation(f);
                ao8 ao8Var = bo8Var.a;
                if (ao8Var != null) {
                    ((mq8) ao8Var).b(false);
                    break;
                }
                break;
        }
    }
}
