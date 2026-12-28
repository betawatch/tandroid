// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g53 implements p53 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ g53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // p53
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                i53 i53Var = (i53) frameLayout;
                i53Var.d.invalidate();
                return i53Var.f.j();
            case 1:
                n53 n53Var = (n53) frameLayout;
                n53Var.e.invalidate();
                return n53Var.h.j();
            default:
                rg8 rg8Var = ((sg8) frameLayout).a;
                if (rg8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dj8) rg8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.J();
        }
    }

    @Override // p53
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((i53) frameLayout).f.o();
                break;
            case 1:
                ((n53) frameLayout).h.o();
                break;
            default:
                ((sg8) frameLayout).b.o();
                break;
        }
    }

    @Override // p53
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((i53) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((n53) frameLayout).h.a.g(1, true);
                break;
            default:
                ((sg8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // p53
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                i53 i53Var = (i53) frameLayout;
                f53 f53Var = i53Var.f;
                boolean m = f53Var.m(-90.0f);
                f53Var.i();
                i53Var.d.invalidate();
                return m;
            case 1:
                n53 n53Var = (n53) frameLayout;
                f53 f53Var2 = n53Var.h;
                boolean m2 = f53Var2.m(-90.0f);
                f53Var2.i();
                n53Var.e.invalidate();
                return m2;
            default:
                rg8 rg8Var = ((sg8) frameLayout).a;
                if (rg8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dj8) rg8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.K(-90.0f, false, null);
        }
    }

    @Override // p53
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((i53) frameLayout).f.k();
                break;
            case 1:
                ((n53) frameLayout).h.k();
                break;
            default:
                ((sg8) frameLayout).b.k();
                break;
        }
    }

    @Override // p53
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((i53) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((n53) frameLayout).h.setRotation(f);
                break;
            default:
                sg8 sg8Var = (sg8) frameLayout;
                sg8Var.b.setRotation(f);
                rg8 rg8Var = sg8Var.a;
                if (rg8Var != null) {
                    ((dj8) rg8Var).b(false);
                    break;
                }
                break;
        }
    }
}
