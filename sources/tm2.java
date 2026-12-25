// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tm2 implements w3d {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ tm2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // w3d
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                j89 j89Var = (j89) this.c;
                ProfileActivity profileActivity = j89Var.n;
                int k = profileActivity.r0.H0.k(i);
                j89Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        j89Var.c();
                        break;
                    } else {
                        cn.h3(new s69(j89Var, (byte) 2), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // w3d
    public final void b(float f, int i, int i2) {
        ia5 ia5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((q99) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                ia5Var = ((e) ((j89) view).n).glassEngine;
                ia5Var.g();
                break;
        }
    }

    @Override // w3d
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
        q99 q99Var = (q99) this.c;
        if (q99Var.A0 != null) {
            int currentItem = q99Var.getCurrentItem();
            int k = q99Var.A0.k(currentItem) + q99Var.A0.j();
            if (currentItem != k) {
                q99Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
