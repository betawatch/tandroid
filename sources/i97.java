// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ long d;

    public /* synthetic */ i97(rd7 rd7Var, bvb bvbVar, long j, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = bvbVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bvb bvbVar = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.D(j, bvbVar.text);
                jq7.f(rd7Var.currentAccount).k(jq7.N5, Long.valueOf(j));
                break;
            default:
                rd7Var.D(j, bvbVar.text);
                rd7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
