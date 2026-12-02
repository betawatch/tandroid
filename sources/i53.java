// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                jd8 jd8Var = ((kd8) frameLayout).a;
                if (jd8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((vf8) jd8Var).a;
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
                ((kd8) frameLayout).b.o();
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
                ((kd8) frameLayout).b.a.g(1, true);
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
                jd8 jd8Var = ((kd8) frameLayout).a;
                if (jd8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((vf8) jd8Var).a;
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
                ((kd8) frameLayout).b.k();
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
                kd8 kd8Var = (kd8) frameLayout;
                kd8Var.b.setRotation(f);
                jd8 jd8Var = kd8Var.a;
                if (jd8Var != null) {
                    ((vf8) jd8Var).b(false);
                    break;
                }
                break;
        }
    }
}
