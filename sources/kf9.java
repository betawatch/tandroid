// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kf9 extends zba {
    public final /* synthetic */ mf9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf9(mf9 mf9Var, jf9 jf9Var) {
        super(jf9Var);
        this.e = mf9Var;
    }

    @Override // zba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
