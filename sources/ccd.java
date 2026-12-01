// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ccd implements zd0 {
    public final /* synthetic */ d35 a;

    public ccd(d35 d35Var) {
        this.a = d35Var;
    }

    @Override // zd0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ud9 ud9Var = this.a.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(1, valueOf));
    }
}
