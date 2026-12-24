// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum l9c extends t9c {
    public l9c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        char d = rl1Var.d();
        if (d == 0) {
            d7cVar.m(this);
            u6cVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            d7cVar.c = t9c.C0;
            return;
        }
        o7c o7cVar = t9c.a;
        if (d == '>') {
            d7cVar.m(this);
            d7cVar.j();
            d7cVar.c = o7cVar;
        } else {
            if (d != 65535) {
                u6cVar.g.append(d);
                return;
            }
            d7cVar.l(this);
            d7cVar.j();
            d7cVar.c = o7cVar;
        }
    }
}
