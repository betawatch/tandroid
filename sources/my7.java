// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class my7 extends t7a {
    public final /* synthetic */ ry7 d;

    public my7(ry7 ry7Var) {
        this.d = ry7Var;
    }

    @Override // t7a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // t7a
    public final CharSequence d() {
        ry7 ry7Var = this.d;
        dnc dncVar = ry7Var.v0;
        int i = ry7Var.I;
        return dncVar != null ? (CharSequence) dncVar.a(Integer.valueOf(i)) : ry7Var.d(i);
    }
}
