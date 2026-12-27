// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class c83 implements l83 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ c83(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // l83
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                e83 e83Var = (e83) frameLayout;
                e83Var.d.invalidate();
                return e83Var.f.j();
            case 1:
                j83 j83Var = (j83) frameLayout;
                j83Var.e.invalidate();
                return j83Var.h.j();
            default:
                ap8 ap8Var = ((bp8) frameLayout).a;
                if (ap8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((mr8) ap8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.J();
        }
    }

    @Override // l83
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.o();
                break;
            case 1:
                ((j83) frameLayout).h.o();
                break;
            default:
                ((bp8) frameLayout).b.o();
                break;
        }
    }

    @Override // l83
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((j83) frameLayout).h.a.g(1, true);
                break;
            default:
                ((bp8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // l83
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                e83 e83Var = (e83) frameLayout;
                b83 b83Var = e83Var.f;
                boolean m = b83Var.m(-90.0f);
                b83Var.i();
                e83Var.d.invalidate();
                return m;
            case 1:
                j83 j83Var = (j83) frameLayout;
                b83 b83Var2 = j83Var.h;
                boolean m2 = b83Var2.m(-90.0f);
                b83Var2.i();
                j83Var.e.invalidate();
                return m2;
            default:
                ap8 ap8Var = ((bp8) frameLayout).a;
                if (ap8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((mr8) ap8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override // l83
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.k();
                break;
            case 1:
                ((j83) frameLayout).h.k();
                break;
            default:
                ((bp8) frameLayout).b.k();
                break;
        }
    }

    @Override // l83
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((e83) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((j83) frameLayout).h.setRotation(f);
                break;
            default:
                bp8 bp8Var = (bp8) frameLayout;
                bp8Var.b.setRotation(f);
                ap8 ap8Var = bp8Var.a;
                if (ap8Var != null) {
                    ((mr8) ap8Var).b(false);
                    break;
                }
                break;
        }
    }
}
