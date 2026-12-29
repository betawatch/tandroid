// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pe9 extends hba {
    public final /* synthetic */ re9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe9(re9 re9Var, oe9 oe9Var) {
        super(oe9Var);
        this.e = re9Var;
    }

    @Override // hba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
