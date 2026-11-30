// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq1 implements lg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oq1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // lg7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                cv1 cv1Var = ((qq1) obj).b;
                if (i > 0 && cv1Var.getParentActivity() != null) {
                    e31.b0(cv1Var).m(this.b ? d31.H : d31.J, i, 0, 0, cv1Var.Ca).j();
                    break;
                }
                break;
            default:
                pq1 pq1Var = (pq1) obj;
                cv1 cv1Var2 = pq1Var.b.b;
                if (i < 50) {
                    cv1Var2.Ha(cv1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = cv1Var2.e;
                    TLRPC.User user = cv1Var2.f;
                    boolean z = this.b;
                    ij.r(cv1Var2, true, chat, user, false, false, false, z, new td1(pq1Var, z));
                    break;
                }
        }
    }
}
