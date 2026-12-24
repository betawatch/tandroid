// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class oi1 extends zba {
    public final /* synthetic */ fj1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(fj1 fj1Var, ni1 ni1Var) {
        super(ni1Var);
        this.e = fj1Var;
    }

    @Override // zba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
