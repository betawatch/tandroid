// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum t8c extends t9c {
    public t8c() {
        super("CommentEndDash", 47);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char d = rl1Var.d();
        s8c s8cVar = t9c.k0;
        if (d == 0) {
            d7cVar.m(this);
            StringBuilder sb = t6cVar.e;
            sb.append('-');
            sb.append((char) 65533);
            d7cVar.c = s8cVar;
            return;
        }
        if (d == '-') {
            d7cVar.c = t9c.m0;
            return;
        }
        if (d == 65535) {
            d7cVar.l(this);
            d7cVar.i();
            d7cVar.c = t9c.a;
        } else {
            StringBuilder sb2 = t6cVar.e;
            sb2.append('-');
            sb2.append(d);
            d7cVar.c = s8cVar;
        }
    }
}
