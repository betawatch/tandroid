// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv3 b;

    public /* synthetic */ ew0(gv3 gv3Var, byte b) {
        this.a = b;
        this.b = gv3Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        gv3 gv3Var = this.b;
        switch (b) {
            case 0:
                hm.t1(gv3Var);
                hm.d3((Runnable) obj, 80L);
                break;
            default:
                gv3Var.H(((Integer) obj).intValue());
                break;
        }
    }
}
