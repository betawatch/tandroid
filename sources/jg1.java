// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jg1 extends m8 {
    public final /* synthetic */ xg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg1(xg1 xg1Var, ig1 ig1Var) {
        super(ig1Var, -2, -2);
        this.o = xg1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        xg1 xg1Var = this.o;
        if (xg1Var.H0 != this) {
            return;
        }
        t31.e();
        xg1Var.H0 = null;
    }
}
