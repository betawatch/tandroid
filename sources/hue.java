// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum hue extends wue {
    public hue() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        xre xreVar = gseVar.m;
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.m(this);
            xreVar.f.append((char) 65533);
            return;
        }
        if (d == '\'') {
            gseVar.c = wue.z0;
            return;
        }
        rse rseVar = wue.a;
        if (d == '>') {
            gseVar.m(this);
            gseVar.j();
            gseVar.c = rseVar;
        } else {
            if (d != 65535) {
                xreVar.f.append(d);
                return;
            }
            gseVar.l(this);
            gseVar.j();
            gseVar.c = rseVar;
        }
    }
}
