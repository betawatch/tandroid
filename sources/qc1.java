// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qc1 {
    public Serializable a;
    public sc1 b;
    public au9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        sc1 sc1Var = this.b;
        if (sc1Var == null || !sc1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        au9 au9Var;
        sc1 sc1Var = this.b;
        if (sc1Var != null) {
            rc1 rc1Var = sc1Var.b;
            if (!rc1Var.isDone()) {
                rc1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (au9Var = this.c) == null) {
            return;
        }
        au9Var.k(null);
    }
}
