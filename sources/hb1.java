// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hb1 {
    public Serializable a;
    public jb1 b;
    public mm9 c;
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
        mm9 mm9Var;
        jb1 jb1Var = this.b;
        if (jb1Var != null) {
            ib1 ib1Var = jb1Var.b;
            if (!ib1Var.isDone()) {
                ib1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (mm9Var = this.c) == null) {
            return;
        }
        mm9Var.k(null);
    }
}
