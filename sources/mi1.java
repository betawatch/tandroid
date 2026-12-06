// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mi1 extends h8a {
    public final /* synthetic */ dj1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi1(dj1 dj1Var, li1 li1Var) {
        super(li1Var);
        this.e = dj1Var;
    }

    @Override // h8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
