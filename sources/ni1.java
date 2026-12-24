// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ni1 extends o8 {
    public final /* synthetic */ aj1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(aj1 aj1Var, mi1 mi1Var) {
        super(mi1Var, -2, -2);
        this.p = aj1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        aj1 aj1Var = this.p;
        if (aj1Var.K0 != this) {
            return;
        }
        w51.e();
        aj1Var.K0 = null;
    }
}
