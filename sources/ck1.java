// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ck1 extends gia {
    public final /* synthetic */ tk1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck1(tk1 tk1Var, bk1 bk1Var) {
        super(bk1Var);
        this.e = tk1Var;
    }

    @Override // gia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
