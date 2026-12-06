// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class e92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o92 b;

    public /* synthetic */ e92(o92 o92Var, byte b) {
        this.a = b;
        this.b = o92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o92 o92Var = this.b;
        switch (b) {
            case 0:
                o92 o92Var2 = this.b;
                o92Var2.W(true, 2147483646, 0, 0L, false);
                kb7 kb7Var = o92Var2.l0;
                if (kb7Var != null) {
                    kb7Var.f(false);
                    o92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                o92 o92Var3 = this.b;
                o92Var3.W(false, 0, 0, 0L, false);
                kb7 kb7Var2 = o92Var3.l0;
                if (kb7Var2 != null) {
                    kb7Var2.f(true);
                    o92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!uic.h(o92Var.J).p()) {
                    new tr8(o92Var.d.k1, o92Var.getContext(), o92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (o92Var.a0 && o92Var.c0 == null && o92Var.d0 == 0) {
                    o92Var.p0();
                    break;
                }
                break;
            case 4:
                tp9 tp9Var = o92Var.L;
                if (tp9Var != null) {
                    tp9Var.setSendEnabled(o92Var.K.P3());
                    break;
                }
                break;
            default:
                o92Var.x0();
                break;
        }
    }
}
