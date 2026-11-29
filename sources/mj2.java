// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mj2 implements flc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ mj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // flc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                nu8 nu8Var = (nu8) this.c;
                ProfileActivity profileActivity = nu8Var.n;
                int k = profileActivity.o0.E0.k(i);
                nu8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        nu8Var.c();
                        break;
                    } else {
                        hm.d3(new aj8(nu8Var, (byte) 12), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // flc
    public final void b(float f, int i, int i2) {
        o05 o05Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((tv8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                o05Var = ((e) ((nu8) view).n).glassEngine;
                o05Var.g();
                break;
        }
    }

    @Override // flc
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
        tv8 tv8Var = (tv8) this.c;
        if (tv8Var.x0 != null) {
            int currentItem = tv8Var.getCurrentItem();
            int k = tv8Var.x0.k(currentItem) + tv8Var.x0.j();
            if (currentItem != k) {
                tv8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
