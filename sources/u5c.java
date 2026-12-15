// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum u5c extends a7c {
    public u5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        v4c v4cVar = a7c.a;
        if (d == '>') {
            k4cVar.i.l = true;
            k4cVar.k();
            k4cVar.c = v4cVar;
        } else if (d == 65535) {
            k4cVar.l(this);
            k4cVar.c = v4cVar;
        } else {
            k4cVar.m(this);
            ul1Var.q();
            k4cVar.c = a7c.X;
        }
    }
}
