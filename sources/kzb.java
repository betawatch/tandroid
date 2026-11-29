// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum kzb extends szb {
    public kzb() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.m(this);
            twbVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            cxbVar.c = szb.C0;
            return;
        }
        nxb nxbVar = szb.a;
        if (d == '>') {
            cxbVar.m(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        } else {
            if (d != 65535) {
                twbVar.g.append(d);
                return;
            }
            cxbVar.l(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        }
    }
}
