// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8b b;

    public /* synthetic */ pz7(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                h08 h08Var = j8bVar.U1;
                if (h08Var != null) {
                    h08Var.E0();
                    break;
                }
                break;
            default:
                j8bVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
