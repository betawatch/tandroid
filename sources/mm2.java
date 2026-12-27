// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mm2 implements yme {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ mm2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // yme
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                f89 f89Var = (f89) this.c;
                ProfileActivity profileActivity = f89Var.n;
                int k = profileActivity.r0.H0.k(i);
                byte b = 0;
                f89Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        f89Var.c();
                        break;
                    } else {
                        an.i3(new e89(f89Var, b), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        da5 da5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((m99) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                da5Var = ((e) ((f89) view).n).glassEngine;
                da5Var.g();
                break;
        }
    }

    @Override // yme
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
        m99 m99Var = (m99) this.c;
        if (m99Var.A0 != null) {
            int currentItem = m99Var.getCurrentItem();
            int k = m99Var.A0.k(currentItem) + m99Var.A0.j();
            if (currentItem != k) {
                m99Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
