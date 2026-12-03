// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum p0c extends q2c {
    public p0c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.j()) {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        char d = kl1Var.d();
        o0c o0cVar = q2c.L;
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.f((char) 65533);
            a0cVar.c = o0cVar;
        } else if (d == '-') {
            a0cVar.f(d);
            a0cVar.c = q2c.N;
        } else if (d == '<') {
            a0cVar.c = q2c.O;
        } else {
            a0cVar.f(d);
            a0cVar.c = o0cVar;
        }
    }
}
