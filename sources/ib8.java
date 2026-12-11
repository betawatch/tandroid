// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ib8 extends u8a {
    public final /* synthetic */ lb8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib8(lb8 lb8Var, hb8 hb8Var) {
        super(hb8Var);
        this.e = lb8Var;
    }

    @Override // u8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
