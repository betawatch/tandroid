// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub5 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe5 b;

    public /* synthetic */ ub5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    li7.s1(xe5Var.j1.a).Z3(updates, false);
                } else {
                    xe5Var.getClass();
                }
                am.f3(new lb5(xe5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    li7.s1(xe5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
