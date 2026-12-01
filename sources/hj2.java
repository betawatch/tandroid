// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hj2 implements fnc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ hj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // fnc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                qw8 qw8Var = (qw8) this.c;
                ProfileActivity profileActivity = qw8Var.n;
                int k = profileActivity.o0.E0.k(i);
                qw8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        qw8Var.c();
                        break;
                    } else {
                        gl.e3(new dl8(qw8Var, (byte) 13), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // fnc
    public final void b(float f, int i, int i2) {
        k15 k15Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((wx8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                k15Var = ((e) ((qw8) view).n).glassEngine;
                k15Var.g();
                break;
        }
    }

    @Override // fnc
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
        wx8 wx8Var = (wx8) this.c;
        if (wx8Var.x0 != null) {
            int currentItem = wx8Var.getCurrentItem();
            int k = wx8Var.x0.k(currentItem) + wx8Var.x0.j();
            if (currentItem != k) {
                wx8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
