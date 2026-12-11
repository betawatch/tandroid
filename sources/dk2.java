// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dk2 implements kqc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ dk2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // kqc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                wz8 wz8Var = (wz8) this.c;
                ProfileActivity profileActivity = wz8Var.n;
                int k = profileActivity.o0.E0.k(i);
                wz8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        wz8Var.c();
                        break;
                    } else {
                        am.g3(new ok8(wz8Var, (byte) 22), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // kqc
    public final void b(float f, int i, int i2) {
        y35 y35Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((e19) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                y35Var = ((e) ((wz8) view).n).glassEngine;
                y35Var.g();
                break;
        }
    }

    @Override // kqc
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
        e19 e19Var = (e19) this.c;
        if (e19Var.x0 != null) {
            int currentItem = e19Var.getCurrentItem();
            int k = e19Var.x0.k(currentItem) + e19Var.x0.j();
            if (currentItem != k) {
                e19Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
