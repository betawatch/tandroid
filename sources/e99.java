// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e99 extends h5a {
    public final /* synthetic */ g99 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e99(g99 g99Var, d99 d99Var) {
        super(d99Var);
        this.e = g99Var;
    }

    @Override // h5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
