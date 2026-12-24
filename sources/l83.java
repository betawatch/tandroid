// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l83 implements u83 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ l83(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // u83
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                n83 n83Var = (n83) frameLayout;
                n83Var.d.invalidate();
                return n83Var.f.j();
            case 1:
                s83 s83Var = (s83) frameLayout;
                s83Var.e.invalidate();
                return s83Var.h.j();
            default:
                ep8 ep8Var = ((fp8) frameLayout).a;
                if (ep8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((rr8) ep8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.K();
        }
    }

    @Override // u83
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((n83) frameLayout).f.o();
                break;
            case 1:
                ((s83) frameLayout).h.o();
                break;
            default:
                ((fp8) frameLayout).b.o();
                break;
        }
    }

    @Override // u83
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((n83) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((s83) frameLayout).h.a.g(1, true);
                break;
            default:
                ((fp8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // u83
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                n83 n83Var = (n83) frameLayout;
                k83 k83Var = n83Var.f;
                boolean m = k83Var.m(-90.0f);
                k83Var.i();
                n83Var.d.invalidate();
                return m;
            case 1:
                s83 s83Var = (s83) frameLayout;
                k83 k83Var2 = s83Var.h;
                boolean m2 = k83Var2.m(-90.0f);
                k83Var2.i();
                s83Var.e.invalidate();
                return m2;
            default:
                ep8 ep8Var = ((fp8) frameLayout).a;
                if (ep8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((rr8) ep8Var).a;
                Drawable[] drawableArr = PhotoViewer.i9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // u83
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((n83) frameLayout).f.k();
                break;
            case 1:
                ((s83) frameLayout).h.k();
                break;
            default:
                ((fp8) frameLayout).b.k();
                break;
        }
    }

    @Override // u83
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((n83) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((s83) frameLayout).h.setRotation(f);
                break;
            default:
                fp8 fp8Var = (fp8) frameLayout;
                fp8Var.b.setRotation(f);
                ep8 ep8Var = fp8Var.a;
                if (ep8Var != null) {
                    ((rr8) ep8Var).b(false);
                    break;
                }
                break;
        }
    }
}
