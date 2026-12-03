// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ua1 {
    public Serializable a;
    public wa1 b;
    public dj9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        wa1 wa1Var = this.b;
        if (wa1Var == null || !wa1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        dj9 dj9Var;
        wa1 wa1Var = this.b;
        if (wa1Var != null) {
            va1 va1Var = wa1Var.b;
            if (!va1Var.isDone()) {
                va1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (dj9Var = this.c) == null) {
            return;
        }
        dj9Var.k(null);
    }
}
