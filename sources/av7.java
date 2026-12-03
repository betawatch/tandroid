// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
