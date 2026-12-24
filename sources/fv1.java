// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fv1 extends r11 {
    public final /* synthetic */ yd2 d;
    public final /* synthetic */ jv1 e;

    public fv1(jv1 jv1Var, yd2 yd2Var) {
        this.e = jv1Var;
        this.d = yd2Var;
    }

    @Override // r11
    public final void c(boolean z) {
        if (z) {
            return;
        }
        bm.h3(new eq1(this.e.a, (byte) 9), 250L);
    }

    @Override // r11
    public final void d() {
        zv1 zv1Var = this.e.a;
        yd2 yd2Var = this.d;
        zv1Var.Ac = yd2Var.getMessageObject().i1();
        zv1Var.Bc = 2;
        zv1Var.Cc = null;
        yd2Var.invalidate();
    }
}
