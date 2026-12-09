// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rp6 implements ob6 {
    public final /* synthetic */ aq6 a;

    public rp6(aq6 aq6Var) {
        this.a = aq6Var;
    }

    @Override // ob6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override // ob6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        aq6 aq6Var = this.a;
        ArrayList arrayList = aq6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            aq6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        aq6Var.o0(true);
                        return;
                    } else {
                        sp6 l0 = aq6Var.l0();
                        arrayList.remove(i);
                        aq6Var.k0.add(0, tL_chatInviteExported2);
                        aq6Var.n0(l0);
                        return;
                    }
                }
            }
        }
    }

    @Override // ob6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            bm.g3(new qn6((Object) this, (Object) tLObject, (byte) 2), 200L);
        }
    }
}
