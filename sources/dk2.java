// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dk2 implements uqc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ dk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // uqc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                g09 g09Var = (g09) this.c;
                ProfileActivity profileActivity = g09Var.n;
                int k = profileActivity.o0.E0.k(i);
                g09Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        g09Var.c();
                        break;
                    } else {
                        bm.g3(new mk8(g09Var, (byte) 24), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // uqc
    public final void b(float f, int i, int i2) {
        y35 y35Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((p19) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                y35Var = ((e) ((g09) view).n).glassEngine;
                y35Var.g();
                break;
        }
    }

    @Override // uqc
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
        p19 p19Var = (p19) this.c;
        if (p19Var.x0 != null) {
            int currentItem = p19Var.getCurrentItem();
            int k = p19Var.x0.k(currentItem) + p19Var.x0.j();
            if (currentItem != k) {
                p19Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
