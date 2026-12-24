// default package

import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class eb1 {
    public Serializable a;
    public gb1 b;
    public mo9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        gb1 gb1Var = this.b;
        if (gb1Var == null || !gb1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        mo9 mo9Var;
        gb1 gb1Var = this.b;
        if (gb1Var != null) {
            fb1 fb1Var = gb1Var.b;
            if (!fb1Var.isDone()) {
                fb1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (mo9Var = this.c) == null) {
            return;
        }
        mo9Var.k(null);
    }
}
