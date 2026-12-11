// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum a4c extends a5c {
    public a4c() {
        super("CommentEndDash", 47);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        a2c a2cVar = k2cVar.n;
        char d = rl1Var.d();
        z3c z3cVar = a5c.k0;
        if (d == 0) {
            k2cVar.m(this);
            StringBuilder sb = a2cVar.e;
            sb.append('-');
            sb.append((char) 65533);
            k2cVar.c = z3cVar;
            return;
        }
        if (d == '-') {
            k2cVar.c = a5c.m0;
            return;
        }
        if (d == 65535) {
            k2cVar.l(this);
            k2cVar.i();
            k2cVar.c = a5c.a;
        } else {
            StringBuilder sb2 = a2cVar.e;
            sb2.append('-');
            sb2.append(d);
            k2cVar.c = z3cVar;
        }
    }
}
