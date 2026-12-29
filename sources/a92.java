// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class a92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i92 b;

    public /* synthetic */ a92(i92 i92Var, byte b) {
        this.a = b;
        this.b = i92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i92 i92Var = this.b;
        switch (b) {
            case 0:
                i92 i92Var2 = this.b;
                i92Var2.X(true, 2147483646, 0, 0L, false);
                be7 be7Var = i92Var2.o0;
                if (be7Var != null) {
                    be7Var.f(false);
                    i92Var2.o0 = null;
                    break;
                }
                break;
            case 1:
                i92 i92Var3 = this.b;
                i92Var3.X(false, 0, 0, 0L, false);
                be7 be7Var2 = i92Var3.o0;
                if (be7Var2 != null) {
                    be7Var2.f(true);
                    i92Var3.o0 = null;
                    break;
                }
                break;
            case 2:
                if (!t9f.h(i92Var.M).p()) {
                    new dv8(i92Var.d.n1, i92Var.getContext(), i92Var.M, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (i92Var.d0 && i92Var.f0 == null && i92Var.g0 == 0) {
                    i92Var.q0();
                    break;
                }
                break;
            case 4:
                ks9 ks9Var = i92Var.O;
                if (ks9Var != null) {
                    ks9Var.setSendEnabled(i92Var.N.R3());
                    break;
                }
                break;
            default:
                i92Var.y0();
                break;
        }
    }
}
