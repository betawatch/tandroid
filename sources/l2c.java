// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum l2c extends q2c {
    public l2c() {
        super("CdataSection", 66);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String c;
        StringBuilder sb = a0cVar.h;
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
            ozb ozbVar = new ozb(5, (byte) 2);
            ozbVar.e = sb2;
            a0cVar.g(ozbVar);
            a0cVar.c = q2c.a;
        }
    }
}
