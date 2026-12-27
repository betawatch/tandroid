// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nj8 extends gia {
    public final /* synthetic */ qj8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj8(qj8 qj8Var, mj8 mj8Var) {
        super(mj8Var);
        this.e = qj8Var;
    }

    @Override // gia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
