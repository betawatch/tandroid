// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rk3 extends h8a {
    public final /* synthetic */ xl3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk3(xl3 xl3Var, qk3 qk3Var) {
        super(qk3Var);
        this.e = xl3Var;
    }

    @Override // h8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
