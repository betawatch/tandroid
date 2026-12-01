// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ju7 extends m3a {
    public final /* synthetic */ ou7 d;

    public ju7(ou7 ou7Var) {
        this.d = ou7Var;
    }

    @Override // m3a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // m3a
    public final CharSequence d() {
        ou7 ou7Var = this.d;
        thc thcVar = ou7Var.v0;
        int i = ou7Var.I;
        return thcVar != null ? (CharSequence) thcVar.a(Integer.valueOf(i)) : ou7Var.d(i);
    }
}
