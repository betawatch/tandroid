// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hj2 implements jnc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ hj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // jnc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                rw8 rw8Var = (rw8) this.c;
                ProfileActivity profileActivity = rw8Var.n;
                int k = profileActivity.o0.E0.k(i);
                rw8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        rw8Var.c();
                        break;
                    } else {
                        gl.e3(new bj8(rw8Var, (byte) 15), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // jnc
    public final void b(float f, int i, int i2) {
        j15 j15Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((xx8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                j15Var = ((e) ((rw8) view).n).glassEngine;
                j15Var.g();
                break;
        }
    }

    @Override // jnc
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
        xx8 xx8Var = (xx8) this.c;
        if (xx8Var.x0 != null) {
            int currentItem = xx8Var.getCurrentItem();
            int k = xx8Var.x0.k(currentItem) + xx8Var.x0.j();
            if (currentItem != k) {
                xx8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
