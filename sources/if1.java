// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class if1 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s25 b;

    public /* synthetic */ if1(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.flush();
                break;
            default:
                s25Var.b();
                break;
        }
    }
}
