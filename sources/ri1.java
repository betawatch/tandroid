// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ri1 extends eaa {
    public final /* synthetic */ ij1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(ij1 ij1Var, qi1 qi1Var) {
        super(qi1Var);
        this.e = ij1Var;
    }

    @Override // eaa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
