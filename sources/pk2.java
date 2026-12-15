// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pk2 implements dsc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ pk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // dsc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                y09 y09Var = (y09) this.c;
                ProfileActivity profileActivity = y09Var.n;
                int k = profileActivity.o0.E0.k(i);
                y09Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        y09Var.c();
                        break;
                    } else {
                        bm.g3(new dl8(y09Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // dsc
    public final void b(float f, int i, int i2) {
        j45 j45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((h29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                j45Var = ((e) ((y09) view).n).glassEngine;
                j45Var.g();
                break;
        }
    }

    @Override // dsc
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
        h29 h29Var = (h29) this.c;
        if (h29Var.x0 != null) {
            int currentItem = h29Var.getCurrentItem();
            int k = h29Var.x0.k(currentItem) + h29Var.x0.j();
            if (currentItem != k) {
                h29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
