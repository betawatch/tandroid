// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gi1 extends o8 {
    public final /* synthetic */ ti1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(ti1 ti1Var, fi1 fi1Var) {
        super(fi1Var, -2, -2);
        this.p = ti1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ti1 ti1Var = this.p;
        if (ti1Var.K0 != this) {
            return;
        }
        p51.e();
        ti1Var.K0 = null;
    }
}
