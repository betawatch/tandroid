// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nm2 implements noe {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ nm2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // noe
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                e99 e99Var = (e99) this.c;
                ProfileActivity profileActivity = e99Var.n;
                int k = profileActivity.r0.H0.k(i);
                byte b = 0;
                e99Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        e99Var.c();
                        break;
                    } else {
                        an.i3(new d99(e99Var, b), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // noe
    public final void b(float f, int i, int i2) {
        ea5 ea5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((la9) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                ea5Var = ((e) ((e99) view).n).glassEngine;
                ea5Var.g();
                break;
        }
    }

    @Override // noe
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
        la9 la9Var = (la9) this.c;
        if (la9Var.A0 != null) {
            int currentItem = la9Var.getCurrentItem();
            int k = la9Var.A0.k(currentItem) + la9Var.A0.j();
            if (currentItem != k) {
                la9Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
