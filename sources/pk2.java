// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pk2 implements wvc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ pk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // wvc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                q29 q29Var = (q29) this.c;
                ProfileActivity profileActivity = q29Var.n;
                int k = profileActivity.o0.E0.k(i);
                q29Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        q29Var.c();
                        break;
                    } else {
                        bm.h3(new zm8(q29Var, (byte) 23), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // wvc
    public final void b(float f, int i, int i2) {
        x45 x45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((y39) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                x45Var = ((e) ((q29) view).n).glassEngine;
                x45Var.g();
                break;
        }
    }

    @Override // wvc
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
        y39 y39Var = (y39) this.c;
        if (y39Var.x0 != null) {
            int currentItem = y39Var.getCurrentItem();
            int k = y39Var.x0.k(currentItem) + y39Var.x0.j();
            if (currentItem != k) {
                y39Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
