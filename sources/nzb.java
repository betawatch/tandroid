// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum nzb extends szb {
    public nzb() {
        super("CdataSection", 66);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        String c;
        StringBuilder sb = cxbVar.h;
        String[] strArr = il1Var.h;
        char[] cArr = il1Var.a;
        int p = il1Var.p("]]>");
        if (p != -1) {
            c = il1.c(cArr, strArr, il1Var.e, p);
            il1Var.e += p;
        } else {
            il1Var.b();
            int i = il1Var.e;
            c = il1.c(cArr, strArr, i, il1Var.c - i);
            il1Var.e = il1Var.c;
        }
        sb.append(c);
        if (il1Var.k("]]>") || il1Var.j()) {
            String sb2 = sb.toString();
            qwb qwbVar = new qwb(5, (byte) 2);
            qwbVar.e = sb2;
            cxbVar.g(qwbVar);
            cxbVar.c = szb.a;
        }
    }
}
