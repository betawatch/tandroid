// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l00 b;

    public /* synthetic */ e5a(l00 l00Var, byte b) {
        this.a = b;
        this.b = l00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l00 l00Var = this.b;
        switch (b) {
            case 0:
                pm.J3(((h4a) l00Var.j2).h);
                break;
            default:
                l00Var.requestFocus();
                break;
        }
    }
}
