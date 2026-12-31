// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;
    public final /* synthetic */ yy c;

    public /* synthetic */ o38(q38 q38Var, yy yyVar, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = yyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yy yyVar = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.p(yyVar, true);
                break;
            default:
                q38Var.f.f(new o38(q38Var, yyVar, (byte) 0));
                break;
        }
    }
}
