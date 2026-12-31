// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gbf implements s26, r26 {
    public final /* synthetic */ ecf a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ d31 c;
    public final /* synthetic */ hp2 d;

    public /* synthetic */ gbf(ecf ecfVar, z77 z77Var, d31 d31Var, hp2 hp2Var) {
        this.a = ecfVar;
        this.b = z77Var;
        this.c = d31Var;
        this.d = hp2Var;
    }

    @Override // s26
    public final void a(String str) {
        pm.h3(new iza(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // r26
    public final void m(Exception exc) {
        pm.h3(new cva((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 19));
    }
}
