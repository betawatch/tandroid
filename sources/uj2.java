// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uj2 implements tpc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ uj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // tpc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                oy8 oy8Var = (oy8) this.c;
                ProfileActivity profileActivity = oy8Var.n;
                int k = profileActivity.o0.E0.k(i);
                oy8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        oy8Var.c();
                        break;
                    } else {
                        pl.f3(new vj8(oy8Var, (byte) 19), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // tpc
    public final void b(float f, int i, int i2) {
        n25 n25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((wz8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                n25Var = ((e) ((oy8) view).n).glassEngine;
                n25Var.g();
                break;
        }
    }

    @Override // tpc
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
        wz8 wz8Var = (wz8) this.c;
        if (wz8Var.x0 != null) {
            int currentItem = wz8Var.getCurrentItem();
            int k = wz8Var.x0.k(currentItem) + wz8Var.x0.j();
            if (currentItem != k) {
                wz8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
