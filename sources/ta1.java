// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ta1 {
    public Serializable a;
    public va1 b;
    public cj9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        va1 va1Var = this.b;
        if (va1Var == null || !va1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        cj9 cj9Var;
        va1 va1Var = this.b;
        if (va1Var != null) {
            ua1 ua1Var = va1Var.b;
            if (!ua1Var.isDone()) {
                ua1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (cj9Var = this.c) == null) {
            return;
        }
        cj9Var.k(null);
    }
}
