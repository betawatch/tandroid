// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class iqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugc b;
    public final /* synthetic */ kc3 c;

    public /* synthetic */ iqc(ugc ugcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = ugcVar;
        this.c = kc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ugc ugcVar = this.b;
                kc3 kc3Var = this.c;
                jqc jqcVar = (jqc) ugcVar.c;
                String str = smc.a;
                zc3 zc3Var = ((m94) jqcVar).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                break;
            default:
                ugc ugcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                jqc jqcVar2 = (jqc) ugcVar2.c;
                String str2 = smc.a;
                r94 r94Var = ((m94) jqcVar2).a;
                zc3 zc3Var2 = r94Var.s;
                ok R = zc3Var2.R((c67) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                r94Var.S = null;
                break;
        }
    }
}
