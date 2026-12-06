// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ko6 implements ia6 {
    public final /* synthetic */ to6 a;

    public ko6(to6 to6Var) {
        this.a = to6Var;
    }

    @Override // ia6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override // ia6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        to6 to6Var = this.a;
        ArrayList arrayList = to6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            to6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        to6Var.o0(true);
                        return;
                    } else {
                        lo6 l0 = to6Var.l0();
                        arrayList.remove(i);
                        to6Var.k0.add(0, tL_chatInviteExported2);
                        to6Var.n0(l0);
                        return;
                    }
                }
            }
        }
    }

    @Override // ia6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            ul.f3(new j86(this, tLObject, (byte) 29), 200L);
        }
    }
}
