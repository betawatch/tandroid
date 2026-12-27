// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui8 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj8 b;

    public /* synthetic */ ui8(xj8 xj8Var, byte b) {
        this.a = b;
        this.b = xj8Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        xj8 xj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                yt1 yt1Var = xj8Var.M;
                if (yt1Var != null) {
                    yt1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                xj8Var.r = false;
                xj8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    xj8Var.I0();
                    xj8Var.finishFragment();
                    xj8Var.Q0();
                    break;
                }
                break;
        }
    }
}
