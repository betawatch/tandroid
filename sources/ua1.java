// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ua1 {
    public Serializable a;
    public wa1 b;
    public jk9 c;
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
        jk9 jk9Var;
        wa1 wa1Var = this.b;
        if (wa1Var != null) {
            va1 va1Var = wa1Var.b;
            if (!va1Var.isDone()) {
                va1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (jk9Var = this.c) == null) {
            return;
        }
        jk9Var.k(null);
    }
}
