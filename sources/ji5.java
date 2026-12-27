// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji5 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ ji5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nl5 nl5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    wp7.w1(nl5Var.m1.a).f4(updates, false);
                } else {
                    nl5Var.getClass();
                }
                an.h3(new ci5(nl5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    wp7.w1(nl5Var.m1.a).f4(updates, false);
                    break;
                }
                break;
        }
    }
}
