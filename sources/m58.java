// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m58 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p68 b;

    public /* synthetic */ m58(p68 p68Var, byte b) {
        this.a = b;
        this.b = p68Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        p68 p68Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                is1 is1Var = p68Var.J;
                if (is1Var != null) {
                    is1Var.F(num.intValue());
                    break;
                }
                break;
            default:
                p68Var.r = false;
                p68Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    p68Var.A0();
                    p68Var.finishFragment();
                    p68Var.I0();
                    break;
                }
                break;
        }
    }
}
