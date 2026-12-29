// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ce8 extends hba {
    public final /* synthetic */ fe8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce8(fe8 fe8Var, be8 be8Var) {
        super(be8Var);
        this.e = fe8Var;
    }

    @Override // hba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
