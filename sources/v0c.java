// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum v0c extends q2c {
    public v0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char i = kl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            kl1Var.a();
            a0cVar.f((char) 65533);
        } else if (i == '-') {
            a0cVar.f(i);
            a0cVar.a(q2c.T);
        } else if (i == '<') {
            a0cVar.f(i);
            a0cVar.a(q2c.V);
        } else if (i != 65535) {
            a0cVar.h(kl1Var.g('-', '<', 0));
        } else {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
        }
    }
}
