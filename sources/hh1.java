// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hh1 extends v4a {
    public final /* synthetic */ yh1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(yh1 yh1Var, gh1 gh1Var) {
        super(gh1Var);
        this.e = yh1Var;
    }

    @Override // v4a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
