// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kg1 extends m8 {
    public final /* synthetic */ yg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(yg1 yg1Var, jg1 jg1Var) {
        super(jg1Var, -2, -2);
        this.o = yg1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yg1 yg1Var = this.o;
        if (yg1Var.H0 != this) {
            return;
        }
        u31.e();
        yg1Var.H0 = null;
    }
}
