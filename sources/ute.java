// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum ute extends wue {
    public ute() {
        super("CommentStartDash", 45);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        wre wreVar = gseVar.n;
        char d = yl1Var.d();
        vte vteVar = wue.n0;
        if (d == 0) {
            gseVar.m(this);
            wreVar.e.append((char) 65533);
            gseVar.c = vteVar;
            return;
        }
        if (d == '-') {
            gseVar.c = wue.m0;
            return;
        }
        rse rseVar = wue.a;
        if (d == '>') {
            gseVar.m(this);
            gseVar.i();
            gseVar.c = rseVar;
        } else if (d != 65535) {
            wreVar.e.append(d);
            gseVar.c = vteVar;
        } else {
            gseVar.l(this);
            gseVar.i();
            gseVar.c = rseVar;
        }
    }
}
