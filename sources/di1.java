// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class di1 extends h5a {
    public final /* synthetic */ ti1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(ti1 ti1Var, ci1 ci1Var) {
        super(ci1Var);
        this.e = ti1Var;
    }

    @Override // h5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
