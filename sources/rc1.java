// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rc1 {
    public Serializable a;
    public tc1 b;
    public zu9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        tc1 tc1Var = this.b;
        if (tc1Var == null || !tc1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        zu9 zu9Var;
        tc1 tc1Var = this.b;
        if (tc1Var != null) {
            sc1 sc1Var = tc1Var.b;
            if (!sc1Var.isDone()) {
                sc1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (zu9Var = this.c) == null) {
            return;
        }
        zu9Var.k(null);
    }
}
