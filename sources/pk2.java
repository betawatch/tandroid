// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pk2 implements nsc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ pk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // nsc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                c19 c19Var = (c19) this.c;
                ProfileActivity profileActivity = c19Var.n;
                int k = profileActivity.o0.E0.k(i);
                c19Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        c19Var.c();
                        break;
                    } else {
                        bm.g3(new hl8(c19Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // nsc
    public final void b(float f, int i, int i2) {
        m45 m45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((l29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                m45Var = ((e) ((c19) view).n).glassEngine;
                m45Var.g();
                break;
        }
    }

    @Override // nsc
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
        l29 l29Var = (l29) this.c;
        if (l29Var.x0 != null) {
            int currentItem = l29Var.getCurrentItem();
            int k = l29Var.x0.k(currentItem) + l29Var.x0.j();
            if (currentItem != k) {
                l29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
