// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class obf implements s26, r26 {
    public final /* synthetic */ ecf a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ obf(ecf ecfVar, z77 z77Var, long j, int i) {
        this.a = ecfVar;
        this.b = z77Var;
        this.c = j;
        this.d = i;
    }

    @Override // s26
    public final void a(String str) {
        pm.h3(new ibf(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // r26
    public final void m(Exception exc) {
        pm.h3(new bb7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
