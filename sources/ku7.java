// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ku7 extends n3a {
    public final /* synthetic */ pu7 d;

    public ku7(pu7 pu7Var) {
        this.d = pu7Var;
    }

    @Override // n3a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // n3a
    public final CharSequence d() {
        pu7 pu7Var = this.d;
        whc whcVar = pu7Var.v0;
        int i = pu7Var.I;
        return whcVar != null ? (CharSequence) whcVar.a(Integer.valueOf(i)) : pu7Var.d(i);
    }
}
