// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ mkb c;
    public final /* synthetic */ jxb d;
    public final /* synthetic */ s8d e;

    public /* synthetic */ lp1(wu1 wu1Var, mkb mkbVar, jxb jxbVar, s8d s8dVar) {
        this.b = wu1Var;
        this.c = mkbVar;
        this.d = jxbVar;
        this.e = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.e;
        jxb jxbVar = this.d;
        mkb mkbVar = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.v9(mkbVar, jxbVar, s8dVar);
                break;
            default:
                wu1Var.t9(mkbVar, jxbVar, s8dVar);
                break;
        }
    }

    public /* synthetic */ lp1(wu1 wu1Var, jxb jxbVar, mkb mkbVar, s8d s8dVar) {
        this.b = wu1Var;
        this.d = jxbVar;
        this.c = mkbVar;
        this.e = s8dVar;
    }
}
