// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum ifc extends hgc {
    public ifc() {
        super("CommentEnd", 48);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char d = mn1Var.d();
        gfc gfcVar = hgc.n0;
        if (d == 0) {
            rdcVar.m(this);
            StringBuilder sb = hdcVar.e;
            sb.append("--");
            sb.append((char) 65533);
            rdcVar.c = gfcVar;
            return;
        }
        if (d == '!') {
            rdcVar.m(this);
            rdcVar.c = hgc.q0;
            return;
        }
        if (d == '-') {
            rdcVar.m(this);
            hdcVar.e.append('-');
            return;
        }
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.i();
            rdcVar.c = cecVar;
        } else if (d == 65535) {
            rdcVar.l(this);
            rdcVar.i();
            rdcVar.c = cecVar;
        } else {
            rdcVar.m(this);
            StringBuilder sb2 = hdcVar.e;
            sb2.append("--");
            sb2.append(d);
            rdcVar.c = gfcVar;
        }
    }
}
