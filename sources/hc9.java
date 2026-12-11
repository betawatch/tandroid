// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hc9 extends u8a {
    public final /* synthetic */ jc9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc9(jc9 jc9Var, gc9 gc9Var) {
        super(gc9Var);
        this.e = jc9Var;
    }

    @Override // u8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
