// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class av7 extends d4a {
    public final /* synthetic */ fv7 d;

    public av7(fv7 fv7Var) {
        this.d = fv7Var;
    }

    @Override // d4a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // d4a
    public final CharSequence d() {
        fv7 fv7Var = this.d;
        ric ricVar = fv7Var.v0;
        int i = fv7Var.I;
        return ricVar != null ? (CharSequence) ricVar.a(Integer.valueOf(i)) : fv7Var.d(i);
    }
}
