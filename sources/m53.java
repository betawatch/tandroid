// default package

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m53 implements v53 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ m53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // v53
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                o53 o53Var = (o53) frameLayout;
                o53Var.d.invalidate();
                return o53Var.f.j();
            case 1:
                t53 t53Var = (t53) frameLayout;
                t53Var.e.invalidate();
                return t53Var.h.j();
            default:
                ye8 ye8Var = ((ze8) frameLayout).a;
                if (ye8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((kh8) ye8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.K();
        }
    }

    @Override // v53
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((o53) frameLayout).f.o();
                break;
            case 1:
                ((t53) frameLayout).h.o();
                break;
            default:
                ((ze8) frameLayout).b.o();
                break;
        }
    }

    @Override // v53
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((o53) frameLayout).f.a.g(1, true);
                break;
            case 1:
                ((t53) frameLayout).h.a.g(1, true);
                break;
            default:
                ((ze8) frameLayout).b.a.g(1, true);
                break;
        }
    }

    @Override // v53
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                o53 o53Var = (o53) frameLayout;
                l53 l53Var = o53Var.f;
                boolean m = l53Var.m(-90.0f);
                l53Var.i();
                o53Var.d.invalidate();
                return m;
            case 1:
                t53 t53Var = (t53) frameLayout;
                l53 l53Var2 = t53Var.h;
                boolean m2 = l53Var2.m(-90.0f);
                l53Var2.i();
                t53Var.e.invalidate();
                return m2;
            default:
                ye8 ye8Var = ((ze8) frameLayout).a;
                if (ye8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((kh8) ye8Var).a;
                Drawable[] drawableArr = PhotoViewer.e9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override // v53
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((o53) frameLayout).f.k();
                break;
            case 1:
                ((t53) frameLayout).h.k();
                break;
            default:
                ((ze8) frameLayout).b.k();
                break;
        }
    }

    @Override // v53
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((o53) frameLayout).f.setRotation(f);
                break;
            case 1:
                ((t53) frameLayout).h.setRotation(f);
                break;
            default:
                ze8 ze8Var = (ze8) frameLayout;
                ze8Var.b.setRotation(f);
                ye8 ye8Var = ze8Var.a;
                if (ye8Var != null) {
                    ((kh8) ye8Var).b(false);
                    break;
                }
                break;
        }
    }
}
