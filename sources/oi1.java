// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oi1 extends u8a {
    public final /* synthetic */ fj1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(fj1 fj1Var, ni1 ni1Var) {
        super(ni1Var);
        this.e = fj1Var;
    }

    @Override // u8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
