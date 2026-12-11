// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q53 implements z53 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ q53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // z53
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s53 s53Var = (s53) frameLayout;
                s53Var.d.invalidate();
                return s53Var.f.j();
            case 1:
                x53 x53Var = (x53) frameLayout;
                x53Var.e.invalidate();
                return x53Var.h.j();
            default:
                vf8 vf8Var = ((wf8) frameLayout).a;
                if (vf8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((gi8) vf8Var).a;
                Drawable[] drawableArr = PhotoViewer.f9;
                return photoViewer.K();
        }
    }

    @Override // z53
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s53) frameLayout).f.o();
                break;
            case 1:
                ((x53) frameLayout).h.o();
                break;
            default:
                ((wf8) frameLayout).b.o();
                break;
        }
    }

    @Override // z53
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s53) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((x53) frameLayout).h.a.g(1, true);
                break;
            default:
                ((wf8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // z53
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s53 s53Var = (s53) frameLayout;
                p53 p53Var = s53Var.f;
                boolean m = p53Var.m(-90.0f);
                p53Var.i();
                s53Var.d.invalidate();
                return m;
            case 1:
                x53 x53Var = (x53) frameLayout;
                p53 p53Var2 = x53Var.h;
                boolean m2 = p53Var2.m(-90.0f);
                p53Var2.i();
                x53Var.e.invalidate();
                return m2;
            default:
                vf8 vf8Var = ((wf8) frameLayout).a;
                if (vf8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((gi8) vf8Var).a;
                Drawable[] drawableArr = PhotoViewer.f9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // z53
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s53) frameLayout).f.k();
                break;
            case 1:
                ((x53) frameLayout).h.k();
                break;
            default:
                ((wf8) frameLayout).b.k();
                break;
        }
    }

    @Override // z53
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((s53) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((x53) frameLayout).h.setRotation(f);
                break;
            default:
                wf8 wf8Var = (wf8) frameLayout;
                wf8Var.b.setRotation(f);
                vf8 vf8Var = wf8Var.a;
                if (vf8Var != null) {
                    ((gi8) vf8Var).b(false);
                    break;
                }
                break;
        }
    }
}
