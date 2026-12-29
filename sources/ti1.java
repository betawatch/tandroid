// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ti1 extends hba {
    public final /* synthetic */ kj1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti1(kj1 kj1Var, si1 si1Var) {
        super(si1Var);
        this.e = kj1Var;
    }

    @Override // hba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
