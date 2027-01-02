// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pa1 {
    public Serializable a;
    public ra1 b;
    public ee9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        ra1 ra1Var = this.b;
        if (ra1Var == null || !ra1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        ee9 ee9Var;
        ra1 ra1Var = this.b;
        if (ra1Var != null) {
            qa1 qa1Var = ra1Var.b;
            if (!qa1Var.isDone()) {
                qa1Var.l(new w3("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 1));
            }
        }
        if (this.d || (ee9Var = this.c) == null) {
            return;
        }
        ee9Var.k(null);
    }
}
