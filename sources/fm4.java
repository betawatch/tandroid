// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fm4 {
    public final on4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public fm4(on4 on4Var) {
        this.a = on4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            on4 on4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                mn4 mn4Var = on4Var.b;
                if (mn4Var.e()) {
                    mn4Var.G = true;
                    mn4Var.x.start();
                    mn4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = on4Var.a;
            xl0 xl0Var = on4Var.l;
            view.removeOnLayoutChangeListener(xl0Var);
            on4Var.a.addOnLayoutChangeListener(xl0Var);
            on4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
