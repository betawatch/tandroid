// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class an4 {
    public final lo4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public an4(lo4 lo4Var) {
        this.a = lo4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            lo4 lo4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                jo4 jo4Var = lo4Var.b;
                if (jo4Var.e()) {
                    jo4Var.G = true;
                    jo4Var.x.start();
                    jo4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = lo4Var.a;
            il0 il0Var = lo4Var.l;
            view.removeOnLayoutChangeListener(il0Var);
            lo4Var.a.addOnLayoutChangeListener(il0Var);
            lo4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
