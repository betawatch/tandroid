// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class eb1 {
    public Serializable a;
    public gb1 b;
    public ol9 c;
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
        ol9 ol9Var;
        gb1 gb1Var = this.b;
        if (gb1Var != null) {
            fb1 fb1Var = gb1Var.b;
            if (!fb1Var.isDone()) {
                fb1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (ol9Var = this.c) == null) {
            return;
        }
        ol9Var.k(null);
    }
}
