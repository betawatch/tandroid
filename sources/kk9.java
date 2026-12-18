// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kk9 extends zha {
    public final /* synthetic */ mk9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk9(mk9 mk9Var, jk9 jk9Var) {
        super(jk9Var);
        this.e = mk9Var;
    }

    @Override // zha, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
