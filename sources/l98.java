// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l98 extends h5a {
    public final /* synthetic */ o98 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l98(o98 o98Var, k98 k98Var) {
        super(k98Var);
        this.e = o98Var;
    }

    @Override // h5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
