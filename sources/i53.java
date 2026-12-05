// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i53 implements r53 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ i53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // r53
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                k53 k53Var = (k53) frameLayout;
                k53Var.d.invalidate();
                return k53Var.f.j();
            case 1:
                p53 p53Var = (p53) frameLayout;
                p53Var.e.invalidate();
                return p53Var.h.j();
            default:
                re8 re8Var = ((se8) frameLayout).a;
                if (re8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dh8) re8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.K();
        }
    }

    @Override // r53
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.o();
                break;
            case 1:
                ((p53) frameLayout).h.o();
                break;
            default:
                ((se8) frameLayout).b.o();
                break;
        }
    }

    @Override // r53
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((p53) frameLayout).h.a.g(1, true);
                break;
            default:
                ((se8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // r53
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                k53 k53Var = (k53) frameLayout;
                h53 h53Var = k53Var.f;
                boolean m = h53Var.m(-90.0f);
                h53Var.i();
                k53Var.d.invalidate();
                return m;
            case 1:
                p53 p53Var = (p53) frameLayout;
                h53 h53Var2 = p53Var.h;
                boolean m2 = h53Var2.m(-90.0f);
                h53Var2.i();
                p53Var.e.invalidate();
                return m2;
            default:
                re8 re8Var = ((se8) frameLayout).a;
                if (re8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dh8) re8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // r53
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.k();
                break;
            case 1:
                ((p53) frameLayout).h.k();
                break;
            default:
                ((se8) frameLayout).b.k();
                break;
        }
    }

    @Override // r53
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((k53) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((p53) frameLayout).h.setRotation(f);
                break;
            default:
                se8 se8Var = (se8) frameLayout;
                se8Var.b.setRotation(f);
                re8 re8Var = se8Var.a;
                if (re8Var != null) {
                    ((dh8) re8Var).b(false);
                    break;
                }
                break;
        }
    }
}
