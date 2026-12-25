// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o58 extends bga {
    public final /* synthetic */ t58 d;

    public o58(t58 t58Var) {
        this.d = t58Var;
    }

    @Override // bga
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // bga
    public final CharSequence d() {
        t58 t58Var = this.d;
        dxc dxcVar = t58Var.y0;
        int i = t58Var.L;
        return dxcVar != null ? (CharSequence) dxcVar.a(Integer.valueOf(i)) : t58Var.d(i);
    }
}
