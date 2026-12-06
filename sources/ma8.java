// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ma8 extends h8a {
    public final /* synthetic */ pa8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma8(pa8 pa8Var, la8 la8Var) {
        super(la8Var);
        this.e = pa8Var;
    }

    @Override // h8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
