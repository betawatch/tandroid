// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum d6c extends a7c {
    public d6c() {
        super("CommentEndBang", 49);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        z3c z3cVar = k4cVar.n;
        char d = ul1Var.d();
        z5c z5cVar = a7c.k0;
        if (d == 0) {
            k4cVar.m(this);
            StringBuilder sb = z3cVar.e;
            sb.append("--!");
            sb.append((char) 65533);
            k4cVar.c = z5cVar;
            return;
        }
        if (d == '-') {
            z3cVar.e.append("--!");
            k4cVar.c = a7c.l0;
            return;
        }
        v4c v4cVar = a7c.a;
        if (d == '>') {
            k4cVar.i();
            k4cVar.c = v4cVar;
        } else if (d == 65535) {
            k4cVar.l(this);
            k4cVar.i();
            k4cVar.c = v4cVar;
        } else {
            StringBuilder sb2 = z3cVar.e;
            sb2.append("--!");
            sb2.append(d);
            k4cVar.c = z5cVar;
        }
    }
}
