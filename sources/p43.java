// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p43 implements y43 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ p43(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // y43
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                r43 r43Var = (r43) frameLayout;
                r43Var.d.invalidate();
                return r43Var.f.j();
            case 1:
                w43 w43Var = (w43) frameLayout;
                w43Var.e.invalidate();
                return w43Var.h.j();
            default:
                sc8 sc8Var = ((tc8) frameLayout).a;
                if (sc8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((ff8) sc8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.K();
        }
    }

    @Override // y43
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r43) frameLayout).f.o();
                break;
            case 1:
                ((w43) frameLayout).h.o();
                break;
            default:
                ((tc8) frameLayout).b.o();
                break;
        }
    }

    @Override // y43
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r43) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((w43) frameLayout).h.a.g(1, true);
                break;
            default:
                ((tc8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // y43
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                r43 r43Var = (r43) frameLayout;
                o43 o43Var = r43Var.f;
                boolean m = o43Var.m(-90.0f);
                o43Var.i();
                r43Var.d.invalidate();
                return m;
            case 1:
                w43 w43Var = (w43) frameLayout;
                o43 o43Var2 = w43Var.h;
                boolean m2 = o43Var2.m(-90.0f);
                o43Var2.i();
                w43Var.e.invalidate();
                return m2;
            default:
                sc8 sc8Var = ((tc8) frameLayout).a;
                if (sc8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((ff8) sc8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // y43
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r43) frameLayout).f.k();
                break;
            case 1:
                ((w43) frameLayout).h.k();
                break;
            default:
                ((tc8) frameLayout).b.k();
                break;
        }
    }

    @Override // y43
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r43) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((w43) frameLayout).h.setRotation(f);
                break;
            default:
                tc8 tc8Var = (tc8) frameLayout;
                tc8Var.b.setRotation(f);
                sc8 sc8Var = tc8Var.a;
                if (sc8Var != null) {
                    ((ff8) sc8Var).b(false);
                    break;
                }
                break;
        }
    }
}
