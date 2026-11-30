// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ni2 implements ukc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ ni2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // ukc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                eu8 eu8Var = (eu8) this.c;
                ProfileActivity profileActivity = eu8Var.n;
                int k = profileActivity.o0.E0.k(i);
                eu8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        eu8Var.c();
                        break;
                    } else {
                        gl.e3(new om8(eu8Var, (byte) 11), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ukc
    public final void b(float f, int i, int i2) {
        sz4 sz4Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((kv8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                sz4Var = ((e) ((eu8) view).n).glassEngine;
                sz4Var.g();
                break;
        }
    }

    @Override // ukc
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
        kv8 kv8Var = (kv8) this.c;
        if (kv8Var.x0 != null) {
            int currentItem = kv8Var.getCurrentItem();
            int k = kv8Var.x0.k(currentItem) + kv8Var.x0.j();
            if (currentItem != k) {
                kv8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
