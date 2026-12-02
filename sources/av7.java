// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
