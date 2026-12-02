// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum r1c extends q2c {
    public r1c() {
        super("CommentEnd", 48);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char d = jl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d == 0) {
            a0cVar.m(this);
            StringBuilder sb = qzbVar.e;
            sb.append("--");
            sb.append((char) 65533);
            a0cVar.c = p1cVar;
            return;
        }
        if (d == '!') {
            a0cVar.m(this);
            a0cVar.c = q2c.n0;
            return;
        }
        if (d == '-') {
            a0cVar.m(this);
            qzbVar.e.append('-');
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.i();
            a0cVar.c = l0cVar;
        } else if (d == 65535) {
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = l0cVar;
        } else {
            a0cVar.m(this);
            StringBuilder sb2 = qzbVar.e;
            sb2.append("--");
            sb2.append(d);
            a0cVar.c = p1cVar;
        }
    }
}
