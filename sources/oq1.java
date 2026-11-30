// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq1 implements oh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oq1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // oh7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                cv1 cv1Var = ((qq1) obj).b;
                if (i > 0 && cv1Var.getParentActivity() != null) {
                    e31.b0(cv1Var).m(this.b ? d31.H : d31.J, i, 0, 0, cv1Var.Da).j();
                    break;
                }
                break;
            default:
                pq1 pq1Var = (pq1) obj;
                cv1 cv1Var2 = pq1Var.b.b;
                if (i < 50) {
                    cv1Var2.Ga(cv1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = cv1Var2.e;
                    TLRPC.User user = cv1Var2.f;
                    boolean z = this.b;
                    jj.r(cv1Var2, true, chat, user, false, false, false, z, new ce1(pq1Var, z));
                    break;
                }
        }
    }
}
