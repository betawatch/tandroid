// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hb1 {
    public Serializable a;
    public jb1 b;
    public jm9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        jb1 jb1Var = this.b;
        if (jb1Var == null || !jb1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        jm9 jm9Var;
        jb1 jb1Var = this.b;
        if (jb1Var != null) {
            ib1 ib1Var = jb1Var.b;
            if (!ib1Var.isDone()) {
                ib1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (jm9Var = this.c) == null) {
            return;
        }
        jm9Var.k(null);
    }
}
