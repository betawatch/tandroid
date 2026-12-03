// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uj2 implements eoc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ uj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // eoc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                ix8 ix8Var = (ix8) this.c;
                ProfileActivity profileActivity = ix8Var.n;
                int k = profileActivity.o0.E0.k(i);
                ix8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        ix8Var.c();
                        break;
                    } else {
                        ol.e3(new rj8(ix8Var, (byte) 14), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        e25 e25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((oy8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                e25Var = ((e) ((ix8) view).n).glassEngine;
                e25Var.g();
                break;
        }
    }

    @Override // eoc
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
        oy8 oy8Var = (oy8) this.c;
        if (oy8Var.x0 != null) {
            int currentItem = oy8Var.getCurrentItem();
            int k = oy8Var.x0.k(currentItem) + oy8Var.x0.j();
            if (currentItem != k) {
                oy8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
