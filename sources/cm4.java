// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cm4 {
    public final nn4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public cm4(nn4 nn4Var) {
        this.a = nn4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            nn4 nn4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                ln4 ln4Var = nn4Var.b;
                if (ln4Var.e()) {
                    ln4Var.G = true;
                    ln4Var.x.start();
                    ln4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = nn4Var.a;
            xk0 xk0Var = nn4Var.l;
            view.removeOnLayoutChangeListener(xk0Var);
            nn4Var.a.addOnLayoutChangeListener(xk0Var);
            nn4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
