// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oi2 implements cmc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ oi2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // cmc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                nv8 nv8Var = (nv8) this.c;
                ProfileActivity profileActivity = nv8Var.n;
                int k = profileActivity.o0.E0.k(i);
                nv8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        nv8Var.c();
                        break;
                    } else {
                        hl.e3(new hk8(nv8Var, (byte) 11), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // cmc
    public final void b(float f, int i, int i2) {
        n05 n05Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((tw8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                n05Var = ((e) ((nv8) view).n).glassEngine;
                n05Var.g();
                break;
        }
    }

    @Override // cmc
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
        tw8 tw8Var = (tw8) this.c;
        if (tw8Var.x0 != null) {
            int currentItem = tw8Var.getCurrentItem();
            int k = tw8Var.x0.k(currentItem) + tw8Var.x0.j();
            if (currentItem != k) {
                tw8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
