// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ee8 extends zba {
    public final /* synthetic */ he8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee8(he8 he8Var, de8 de8Var) {
        super(de8Var);
        this.e = he8Var;
    }

    @Override // zba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
