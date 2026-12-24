// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt1 implements xs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mt1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // xs7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yx1 yx1Var = ((ot1) obj).b;
                if (i > 0 && yx1Var.getParentActivity() != null) {
                    d61.b0(yx1Var).m(this.b ? c61.K : c61.M, i, 0, 0, yx1Var.Ma).j();
                    break;
                }
                break;
            default:
                nt1 nt1Var = (nt1) obj;
                yx1 yx1Var2 = nt1Var.b.b;
                if (i < 50) {
                    yx1Var2.Oa(yx1Var2.w4, true);
                    break;
                } else {
                    TLRPC.Chat chat = yx1Var2.e;
                    TLRPC.User user = yx1Var2.f;
                    boolean z = this.b;
                    el.r(yx1Var2, true, chat, user, false, false, false, z, new af1(nt1Var, z));
                    break;
                }
        }
    }
}
