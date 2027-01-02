// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc b;

    public /* synthetic */ ic(lc lcVar, byte b) {
        this.a = b;
        this.b = lcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lc lcVar = this.b;
        switch (b) {
            case 0:
                lcVar.V0();
                break;
            default:
                qu3 qu3Var = lcVar.f2;
                qu3Var.d.requestFocus();
                pm.J3(qu3Var.d);
                break;
        }
    }
}
