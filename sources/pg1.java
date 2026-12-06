// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pg1 extends o8 {
    public final /* synthetic */ dh1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg1(dh1 dh1Var, og1 og1Var) {
        super(og1Var, -2, -2);
        this.p = dh1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        dh1 dh1Var = this.p;
        if (dh1Var.H0 != this) {
            return;
        }
        z31.e();
        dh1Var.H0 = null;
    }
}
