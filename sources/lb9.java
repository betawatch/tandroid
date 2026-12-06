// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lb9 extends h8a {
    public final /* synthetic */ nb9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb9(nb9 nb9Var, kb9 kb9Var) {
        super(kb9Var);
        this.e = nb9Var;
    }

    @Override // h8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
