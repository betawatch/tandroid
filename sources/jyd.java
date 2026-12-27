// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum jyd extends izd {
    public jyd() {
        super("CommentEnd", 48);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        iwd iwdVar = swdVar.n;
        char d = hn1Var.d();
        hyd hydVar = izd.n0;
        if (d == 0) {
            swdVar.m(this);
            StringBuilder sb = iwdVar.e;
            sb.append("--");
            sb.append((char) 65533);
            swdVar.c = hydVar;
            return;
        }
        if (d == '!') {
            swdVar.m(this);
            swdVar.c = izd.q0;
            return;
        }
        if (d == '-') {
            swdVar.m(this);
            iwdVar.e.append('-');
            return;
        }
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.i();
            swdVar.c = dxdVar;
        } else if (d == 65535) {
            swdVar.l(this);
            swdVar.i();
            swdVar.c = dxdVar;
        } else {
            swdVar.m(this);
            StringBuilder sb2 = iwdVar.e;
            sb2.append("--");
            sb2.append(d);
            swdVar.c = hydVar;
        }
    }
}
