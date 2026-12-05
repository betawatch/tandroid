// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum a4c extends f4c {
    public a4c() {
        super("CdataSection", 66);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String c;
        StringBuilder sb = p1cVar.h;
        String[] strArr = jl1Var.h;
        char[] cArr = jl1Var.a;
        int p = jl1Var.p("]]>");
        if (p != -1) {
            c = jl1.c(cArr, strArr, jl1Var.e, p);
            jl1Var.e += p;
        } else {
            jl1Var.b();
            int i = jl1Var.e;
            c = jl1.c(cArr, strArr, i, jl1Var.c - i);
            jl1Var.e = jl1Var.c;
        }
        sb.append(c);
        if (jl1Var.k("]]>") || jl1Var.j()) {
            String sb2 = sb.toString();
            d1c d1cVar = new d1c(5, (byte) 2);
            d1cVar.e = sb2;
            p1cVar.g(d1cVar);
            p1cVar.c = f4c.a;
        }
    }
}
