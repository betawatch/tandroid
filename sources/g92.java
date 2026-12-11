// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q92 b;

    public /* synthetic */ g92(q92 q92Var, byte b) {
        this.a = b;
        this.b = q92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q92 q92Var = this.b;
        switch (b) {
            case 0:
                q92 q92Var2 = this.b;
                q92Var2.W(true, 2147483646, 0, 0L, false);
                dc7 dc7Var = q92Var2.l0;
                if (dc7Var != null) {
                    dc7Var.f(false);
                    q92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                q92 q92Var3 = this.b;
                q92Var3.W(false, 0, 0, 0L, false);
                dc7 dc7Var2 = q92Var3.l0;
                if (dc7Var2 != null) {
                    dc7Var2.f(true);
                    q92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!djc.h(q92Var.J).p()) {
                    new os8(q92Var.d.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (q92Var.a0 && q92Var.c0 == null && q92Var.d0 == 0) {
                    q92Var.p0();
                    break;
                }
                break;
            case 4:
                hq9 hq9Var = q92Var.L;
                if (hq9Var != null) {
                    hq9Var.setSendEnabled(q92Var.K.P3());
                    break;
                }
                break;
            default:
                q92Var.x0();
                break;
        }
    }
}
