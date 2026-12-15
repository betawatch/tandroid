// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum l6c extends t6c {
    public l6c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        t3c t3cVar = d4cVar.m;
        char d = ul1Var.d();
        if (d == 0) {
            d4cVar.m(this);
            t3cVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            d4cVar.c = t6c.C0;
            return;
        }
        o4c o4cVar = t6c.a;
        if (d == '>') {
            d4cVar.m(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
        } else {
            if (d != 65535) {
                t3cVar.g.append(d);
                return;
            }
            d4cVar.l(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
        }
    }
}
