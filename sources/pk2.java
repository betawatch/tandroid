// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pk2 implements psc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ pk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // psc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                e19 e19Var = (e19) this.c;
                ProfileActivity profileActivity = e19Var.n;
                int k = profileActivity.o0.E0.k(i);
                e19Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        e19Var.c();
                        break;
                    } else {
                        bm.g3(new il8(e19Var, (byte) 25), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // psc
    public final void b(float f, int i, int i2) {
        o45 o45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((n29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                o45Var = ((e) ((e19) view).n).glassEngine;
                o45Var.g();
                break;
        }
    }

    @Override // psc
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
        n29 n29Var = (n29) this.c;
        if (n29Var.x0 != null) {
            int currentItem = n29Var.getCurrentItem();
            int k = n29Var.x0.k(currentItem) + n29Var.x0.j();
            if (currentItem != k) {
                n29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
