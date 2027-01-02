// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p23 implements y23 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ p23(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // y23
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                r23 r23Var = (r23) frameLayout;
                r23Var.d.invalidate();
                return r23Var.f.j();
            case 1:
                w23 w23Var = (w23) frameLayout;
                w23Var.e.invalidate();
                return w23Var.h.j();
            default:
                wa8 wa8Var = ((xa8) frameLayout).a;
                if (wa8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((ud8) wa8Var).a;
                Drawable[] drawableArr = PhotoViewer.m9;
                return photoViewer.J();
        }
    }

    @Override // y23
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r23) frameLayout).f.o();
                break;
            case 1:
                ((w23) frameLayout).h.o();
                break;
            default:
                ((xa8) frameLayout).b.o();
                break;
        }
    }

    @Override // y23
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r23) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((w23) frameLayout).h.a.g(1, true);
                break;
            default:
                ((xa8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // y23
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                r23 r23Var = (r23) frameLayout;
                o23 o23Var = r23Var.f;
                boolean m = o23Var.m(-90.0f);
                o23Var.i();
                r23Var.d.invalidate();
                return m;
            case 1:
                w23 w23Var = (w23) frameLayout;
                o23 o23Var2 = w23Var.h;
                boolean m2 = o23Var2.m(-90.0f);
                o23Var2.i();
                w23Var.e.invalidate();
                return m2;
            default:
                wa8 wa8Var = ((xa8) frameLayout).a;
                if (wa8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((ud8) wa8Var).a;
                Drawable[] drawableArr = PhotoViewer.m9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // y23
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r23) frameLayout).f.k();
                break;
            case 1:
                ((w23) frameLayout).h.k();
                break;
            default:
                ((xa8) frameLayout).b.k();
                break;
        }
    }

    @Override // y23
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((r23) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((w23) frameLayout).h.setRotation(f);
                break;
            default:
                xa8 xa8Var = (xa8) frameLayout;
                xa8Var.b.setRotation(f);
                wa8 wa8Var = xa8Var.a;
                if (wa8Var != null) {
                    ((ud8) wa8Var).a(false);
                    break;
                }
                break;
        }
    }
}
