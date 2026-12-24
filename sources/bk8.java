// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk8 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl8 b;

    public /* synthetic */ bk8(dl8 dl8Var, byte b) {
        this.a = b;
        this.b = dl8Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        dl8 dl8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                gu1 gu1Var = dl8Var.M;
                if (gu1Var != null) {
                    gu1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                dl8Var.r = false;
                dl8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    dl8Var.I0();
                    dl8Var.finishFragment();
                    dl8Var.Q0();
                    break;
                }
                break;
        }
    }
}
