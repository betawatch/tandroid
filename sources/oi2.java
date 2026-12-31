// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oi2 implements crf {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ oi2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // crf
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                yw8 yw8Var = (yw8) this.c;
                ProfileActivity profileActivity = yw8Var.n;
                int k = profileActivity.r0.H0.k(i);
                yw8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.z()) {
                        yw8Var.c();
                        break;
                    } else {
                        pm.i3(new nv8(yw8Var, (byte) 2), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // crf
    public final void b(float f, int i, int i2) {
        j35 j35Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((ey8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                j35Var = ((e) ((yw8) view).n).glassEngine;
                j35Var.g();
                break;
        }
    }

    @Override // crf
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
        ey8 ey8Var = (ey8) this.c;
        if (ey8Var.A0 != null) {
            int currentItem = ey8Var.getCurrentItem();
            int k = ey8Var.A0.k(currentItem) + ey8Var.A0.j();
            if (currentItem != k) {
                ey8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
