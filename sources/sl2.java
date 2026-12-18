// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sl2 implements x2d {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ sl2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // x2d
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                w79 w79Var = (w79) this.c;
                ProfileActivity profileActivity = w79Var.n;
                int k = profileActivity.r0.H0.k(i);
                w79Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        w79Var.c();
                        break;
                    } else {
                        cm.g3(new pr8(w79Var, (byte) 25), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // x2d
    public final void b(float f, int i, int i2) {
        b95 b95Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((f99) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                b95Var = ((e) ((w79) view).n).glassEngine;
                b95Var.g();
                break;
        }
    }

    @Override // x2d
    public final void c(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    d();
                }
                this.b = i;
                break;
        }
    }

    public final void d() {
        f99 f99Var = (f99) this.c;
        if (f99Var.A0 != null) {
            int currentItem = f99Var.getCurrentItem();
            int k = f99Var.A0.k(currentItem) + f99Var.A0.j();
            if (currentItem != k) {
                f99Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
