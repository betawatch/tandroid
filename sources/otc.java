// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class otc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zob b;
    public final /* synthetic */ fc3 c;

    public /* synthetic */ otc(zob zobVar, fc3 fc3Var, byte b) {
        this.a = b;
        this.b = zobVar;
        this.c = fc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zob zobVar = this.b;
                fc3 fc3Var = this.c;
                qtc qtcVar = (qtc) zobVar.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) qtcVar).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1015, new qc3(U, fc3Var, (byte) 24));
                break;
            default:
                zob zobVar2 = this.b;
                fc3 fc3Var2 = this.c;
                synchronized (fc3Var2) {
                }
                qtc qtcVar2 = (qtc) zobVar2.c;
                String str2 = spc.a;
                o94 o94Var = ((j94) qtcVar2).a;
                uc3 uc3Var2 = o94Var.s;
                ok R = uc3Var2.R((f77) uc3Var2.d.e);
                uc3Var2.V(R, 1020, new uv2(R, fc3Var2, (byte) 17));
                o94Var.S = null;
                break;
        }
    }
}
