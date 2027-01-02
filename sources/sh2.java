// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sh2 implements brf {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ sh2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // brf
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                st8 st8Var = (st8) this.c;
                ProfileActivity profileActivity = st8Var.n;
                int k = profileActivity.r0.H0.k(i);
                byte b = 1;
                st8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.z()) {
                        st8Var.c();
                        break;
                    } else {
                        pm.i3(new xs8(st8Var, b), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        n15 n15Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((wu8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                n15Var = ((e) ((st8) view).n).glassEngine;
                n15Var.g();
                break;
        }
    }

    @Override // brf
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
        wu8 wu8Var = (wu8) this.c;
        if (wu8Var.A0 != null) {
            int currentItem = wu8Var.getCurrentItem();
            int k = wu8Var.A0.k(currentItem) + wu8Var.A0.j();
            if (currentItem != k) {
                wu8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
