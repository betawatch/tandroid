// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class k1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7b b;
    public final /* synthetic */ we3 c;

    public /* synthetic */ k1d(t7b t7bVar, we3 we3Var, byte b) {
        this.a = b;
        this.b = t7bVar;
        this.c = we3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t7b t7bVar = this.b;
                we3 we3Var = this.c;
                m1d m1dVar = (m1d) t7bVar.c;
                String str = swc.a;
                lf3 lf3Var = ((sd4) m1dVar).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1015, new hf3(U, we3Var, (byte) 28));
                break;
            default:
                t7b t7bVar2 = this.b;
                we3 we3Var2 = this.c;
                synchronized (we3Var2) {
                }
                m1d m1dVar2 = (m1d) t7bVar2.c;
                String str2 = swc.a;
                yd4 yd4Var = ((sd4) m1dVar2).a;
                lf3 lf3Var2 = yd4Var.s;
                pl R = lf3Var2.R((qc7) lf3Var2.d.e);
                lf3Var2.V(R, 1020, new uq2(R, we3Var2, (byte) 18));
                yd4Var.S = null;
                break;
        }
    }
}
