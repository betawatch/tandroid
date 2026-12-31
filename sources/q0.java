// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q0 extends h5a {
    public final /* synthetic */ r0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r0 r0Var, p0 p0Var) {
        super(p0Var);
        this.e = r0Var;
    }

    @Override // h5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.c2 = null;
    }
}
