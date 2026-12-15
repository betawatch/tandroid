// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pk2 implements lsc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ pk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // lsc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                b19 b19Var = (b19) this.c;
                ProfileActivity profileActivity = b19Var.n;
                int k = profileActivity.o0.E0.k(i);
                b19Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        b19Var.c();
                        break;
                    } else {
                        bm.g3(new gl8(b19Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // lsc
    public final void b(float f, int i, int i2) {
        l45 l45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((k29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                l45Var = ((e) ((b19) view).n).glassEngine;
                l45Var.g();
                break;
        }
    }

    @Override // lsc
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
        k29 k29Var = (k29) this.c;
        if (k29Var.x0 != null) {
            int currentItem = k29Var.getCurrentItem();
            int k = k29Var.x0.k(currentItem) + k29Var.x0.j();
            if (currentItem != k) {
                k29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
