// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum r8c extends t9c {
    public r8c() {
        super("CommentStartDash", 45);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char d = rl1Var.d();
        s8c s8cVar = t9c.k0;
        if (d == 0) {
            d7cVar.m(this);
            t6cVar.e.append((char) 65533);
            d7cVar.c = s8cVar;
            return;
        }
        if (d == '-') {
            d7cVar.c = t9c.j0;
            return;
        }
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.m(this);
            d7cVar.i();
            d7cVar.c = o7cVar;
        } else if (d != 65535) {
            t6cVar.e.append(d);
            d7cVar.c = s8cVar;
        } else {
            d7cVar.l(this);
            d7cVar.i();
            d7cVar.c = o7cVar;
        }
    }
}
