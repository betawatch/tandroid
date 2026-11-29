// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class is7 extends l1a {
    public final /* synthetic */ ns7 d;

    public is7(ns7 ns7Var) {
        this.d = ns7Var;
    }

    @Override // l1a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // l1a
    public final CharSequence d() {
        ns7 ns7Var = this.d;
        sfc sfcVar = ns7Var.v0;
        int i = ns7Var.I;
        return sfcVar != null ? (CharSequence) sfcVar.a(Integer.valueOf(i)) : ns7Var.d(i);
    }
}
