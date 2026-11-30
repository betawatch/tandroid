// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d78 extends v4a {
    public final /* synthetic */ g78 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d78(g78 g78Var, c78 c78Var) {
        super(c78Var);
        this.e = g78Var;
    }

    @Override // v4a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
