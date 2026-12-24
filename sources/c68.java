// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c68 extends bha {
    public final /* synthetic */ h68 d;

    public c68(h68 h68Var) {
        this.d = h68Var;
    }

    @Override // bha
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // bha
    public final CharSequence d() {
        h68 h68Var = this.d;
        lyc lycVar = h68Var.y0;
        int i = h68Var.L;
        return lycVar != null ? (CharSequence) lycVar.a(Integer.valueOf(i)) : h68Var.d(i);
    }
}
