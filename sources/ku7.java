// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
