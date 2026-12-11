// default package

import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eb1 {
    public Serializable a;
    public gb1 b;
    public gl9 c;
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
        gl9 gl9Var;
        gb1 gb1Var = this.b;
        if (gb1Var != null) {
            fb1 fb1Var = gb1Var.b;
            if (!fb1Var.isDone()) {
                fb1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (gl9Var = this.c) == null) {
            return;
        }
        gl9Var.k(null);
    }
}
