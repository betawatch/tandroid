// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s92 b;

    public /* synthetic */ i92(s92 s92Var, byte b) {
        this.a = b;
        this.b = s92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s92 s92Var = this.b;
        switch (b) {
            case 0:
                s92 s92Var2 = this.b;
                s92Var2.W(true, 2147483646, 0, 0L, false);
                pc7 pc7Var = s92Var2.l0;
                if (pc7Var != null) {
                    pc7Var.f(false);
                    s92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                s92 s92Var3 = this.b;
                s92Var3.W(false, 0, 0, 0L, false);
                pc7 pc7Var2 = s92Var3.l0;
                if (pc7Var2 != null) {
                    pc7Var2.f(true);
                    s92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!njc.h(s92Var.J).p()) {
                    new ys8(s92Var.d.k1, s92Var.getContext(), s92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (s92Var.a0 && s92Var.c0 == null && s92Var.d0 == 0) {
                    s92Var.p0();
                    break;
                }
                break;
            case 4:
                oq9 oq9Var = s92Var.L;
                if (oq9Var != null) {
                    oq9Var.setSendEnabled(s92Var.K.P3());
                    break;
                }
                break;
            default:
                s92Var.x0();
                break;
        }
    }
}
