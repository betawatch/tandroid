// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cdd implements me0 {
    public final /* synthetic */ x35 a;

    public cdd(x35 x35Var) {
        this.a = x35Var;
    }

    @Override // me0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        le9 le9Var = this.a.y;
        le9Var.sendMessage(le9Var.obtainMessage(1, valueOf));
    }
}
