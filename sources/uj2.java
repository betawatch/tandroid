// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uj2 implements doc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ uj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // doc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                hx8 hx8Var = (hx8) this.c;
                ProfileActivity profileActivity = hx8Var.n;
                int k = profileActivity.o0.E0.k(i);
                hx8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        hx8Var.c();
                        break;
                    } else {
                        ol.e3(new qj8(hx8Var, (byte) 14), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // doc
    public final void b(float f, int i, int i2) {
        d25 d25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((ny8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                d25Var = ((e) ((hx8) view).n).glassEngine;
                d25Var.g();
                break;
        }
    }

    @Override // doc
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
        ny8 ny8Var = (ny8) this.c;
        if (ny8Var.x0 != null) {
            int currentItem = ny8Var.getCurrentItem();
            int k = ny8Var.x0.k(currentItem) + ny8Var.x0.j();
            if (currentItem != k) {
                ny8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
