// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jgf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uk9 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ jgf(uk9 uk9Var, int i, long j) {
        this.b = uk9Var;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        uk9 uk9Var = this.b;
        switch (b) {
            case 0:
                lgf lgfVar = (lgf) uk9Var.c;
                String str = lbf.a;
                jc3 jc3Var = ((z94) lgfVar).a.s;
                al R = jc3Var.R((h77) jc3Var.d.e);
                jc3Var.V(R, 1018, new fc3(R, i, j));
                break;
            default:
                lgf lgfVar2 = (lgf) uk9Var.c;
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) lgfVar2).a.s;
                al R2 = jc3Var2.R((h77) jc3Var2.d.e);
                jc3Var2.V(R2, 1021, new fc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ jgf(uk9 uk9Var, long j, int i) {
        this.b = uk9Var;
        this.c = j;
        this.d = i;
    }
}
