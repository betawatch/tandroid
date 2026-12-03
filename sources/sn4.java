// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sn4 {
    public final dp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public sn4(dp4 dp4Var) {
        this.a = dp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            dp4 dp4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                bp4 bp4Var = dp4Var.b;
                if (bp4Var.e()) {
                    bp4Var.G = true;
                    bp4Var.x.start();
                    bp4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = dp4Var.a;
            ul0 ul0Var = dp4Var.l;
            view.removeOnLayoutChangeListener(ul0Var);
            dp4Var.a.addOnLayoutChangeListener(ul0Var);
            dp4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
