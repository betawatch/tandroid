// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k68 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n78 b;

    public /* synthetic */ k68(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                kr1 kr1Var = n78Var.J;
                if (kr1Var != null) {
                    kr1Var.F(num.intValue());
                    break;
                }
                break;
            default:
                n78Var.r = false;
                n78Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    n78Var.z0();
                    n78Var.finishFragment();
                    n78Var.H0();
                    break;
                }
                break;
        }
    }
}
