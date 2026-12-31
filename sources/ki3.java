// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki3 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ ki3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.Z1 = i != 0;
                gg7.h1().edit().putBoolean("askAboutContacts", jl3Var.Z1).apply();
                jl3Var.J2(false);
                break;
            default:
                jl3Var.Z1 = i != 0;
                gg7.h1().edit().putBoolean("askAboutContacts", jl3Var.Z1).commit();
                jl3Var.J2(false);
                break;
        }
    }
}
