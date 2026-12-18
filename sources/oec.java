// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum oec extends lfc {
    public oec() {
        super("CommentEndBang", 49);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        lcc lccVar = vccVar.n;
        char d = qm1Var.d();
        kec kecVar = lfc.n0;
        if (d == 0) {
            vccVar.m(this);
            StringBuilder sb = lccVar.e;
            sb.append("--!");
            sb.append((char) 65533);
            vccVar.c = kecVar;
            return;
        }
        if (d == '-') {
            lccVar.e.append("--!");
            vccVar.c = lfc.o0;
            return;
        }
        gdc gdcVar = lfc.a;
        if (d == '>') {
            vccVar.i();
            vccVar.c = gdcVar;
        } else if (d == 65535) {
            vccVar.l(this);
            vccVar.i();
            vccVar.c = gdcVar;
        } else {
            StringBuilder sb2 = lccVar.e;
            sb2.append("--!");
            sb2.append(d);
            vccVar.c = kecVar;
        }
    }
}
