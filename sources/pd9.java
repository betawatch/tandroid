// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pd9 extends eaa {
    public final /* synthetic */ rd9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd9(rd9 rd9Var, od9 od9Var) {
        super(od9Var);
        this.e = rd9Var;
    }

    @Override // eaa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
