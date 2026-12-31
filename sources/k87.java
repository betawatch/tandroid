// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s87 b;

    public /* synthetic */ k87(s87 s87Var, byte b) {
        this.a = b;
        this.b = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                boolean z = s87Var.g0.d.r;
                pv pvVar = s87Var.f;
                if (!z) {
                    pvVar.D0(pvVar.computeVerticalScrollRange() - (pvVar.computeVerticalScrollExtent() + pvVar.computeVerticalScrollOffset()), ws7.Y3, jb2.V);
                    break;
                } else {
                    pvVar.D0(-pvVar.computeVerticalScrollOffset(), ws7.Y3, jb2.V);
                    break;
                }
            default:
                s87Var.g(true, false);
                break;
        }
    }
}
