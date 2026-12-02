// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
