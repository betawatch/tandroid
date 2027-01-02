// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class og2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg2 b;

    public /* synthetic */ og2(pg2 pg2Var, byte b) {
        this.a = b;
        this.b = pg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pg2 pg2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = pg2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = pg2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
