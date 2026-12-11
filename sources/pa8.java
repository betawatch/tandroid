// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa8 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb8 b;

    public /* synthetic */ pa8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = sb8Var.J;
                if (rs1Var != null) {
                    rs1Var.C(num.intValue());
                    break;
                }
                break;
            default:
                sb8Var.r = false;
                sb8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    sb8Var.B0();
                    sb8Var.finishFragment();
                    sb8Var.J0();
                    break;
                }
                break;
        }
    }
}
