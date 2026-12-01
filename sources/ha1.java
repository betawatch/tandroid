// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ha1 {
    public Serializable a;
    public ja1 b;
    public ni9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        ja1 ja1Var = this.b;
        if (ja1Var == null || !ja1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        ni9 ni9Var;
        ja1 ja1Var = this.b;
        if (ja1Var != null) {
            ia1 ia1Var = ja1Var.b;
            if (!ia1Var.isDone()) {
                ia1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (ni9Var = this.c) == null) {
            return;
        }
        ni9Var.k(null);
    }
}
