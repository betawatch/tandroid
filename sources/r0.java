// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r0 extends u8a {
    public final /* synthetic */ s0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var, q0 q0Var) {
        super(q0Var);
        this.e = s0Var;
    }

    @Override // u8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.Z1 = null;
    }
}
