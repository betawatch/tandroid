// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;
    public final /* synthetic */ oy c;

    public /* synthetic */ t78(v78 v78Var, oy oyVar, byte b) {
        this.a = b;
        this.b = v78Var;
        this.c = oyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.p(oyVar, true);
                break;
            default:
                v78Var.f.f(new t78(v78Var, oyVar, (byte) 0));
                break;
        }
    }
}
