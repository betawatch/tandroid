// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l92 b;

    public /* synthetic */ b92(l92 l92Var, byte b) {
        this.a = b;
        this.b = l92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l92 l92Var = this.b;
        switch (b) {
            case 0:
                l92 l92Var2 = this.b;
                l92Var2.W(true, 2147483646, 0, 0L, false);
                fe7 fe7Var = l92Var2.l0;
                if (fe7Var != null) {
                    fe7Var.f(false);
                    l92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                l92 l92Var3 = this.b;
                l92Var3.W(false, 0, 0, 0L, false);
                fe7 fe7Var2 = l92Var3.l0;
                if (fe7Var2 != null) {
                    fe7Var2.f(true);
                    l92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!znc.h(l92Var.J).p()) {
                    new lv8(l92Var.d.k1, l92Var.getContext(), l92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (l92Var.a0 && l92Var.c0 == null && l92Var.d0 == 0) {
                    l92Var.q0();
                    break;
                }
                break;
            case 4:
                mt9 mt9Var = l92Var.L;
                if (mt9Var != null) {
                    mt9Var.setSendEnabled(l92Var.K.Q3());
                    break;
                }
                break;
            default:
                l92Var.y0();
                break;
        }
    }
}
