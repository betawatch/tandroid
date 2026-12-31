// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nfg implements hf0 {
    public final /* synthetic */ f55 a;

    public nfg(f55 f55Var) {
        this.a = f55Var;
    }

    @Override // hf0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        od9 od9Var = this.a.y;
        od9Var.sendMessage(od9Var.obtainMessage(1, valueOf));
    }
}
