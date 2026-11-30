// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kq1 extends m8 {
    public final /* synthetic */ cv1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq1(cv1 cv1Var, iq1 iq1Var) {
        super(iq1Var, -2, -2);
        this.o = cv1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cv1 cv1Var = this.o;
        if (cv1Var.h9 == this) {
            cv1Var.h9 = null;
            cv1Var.m9 = null;
            cv1Var.l9 = null;
            cv1Var.C0.R = true;
            if (cv1Var.i9) {
                cv1Var.x6(false, true, 0.0f);
            } else {
                cv1Var.i9 = true;
            }
            pr1 pr1Var = cv1Var.a0;
            if (pr1Var == null || pr1Var.getEditField() == null) {
                return;
            }
            cv1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
