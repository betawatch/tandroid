// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sn6 implements r96 {
    public final /* synthetic */ bo6 a;

    public sn6(bo6 bo6Var) {
        this.a = bo6Var;
    }

    @Override // r96
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override // r96
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        bo6 bo6Var = this.a;
        ArrayList arrayList = bo6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            bo6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        bo6Var.o0(true);
                        return;
                    } else {
                        tn6 l0 = bo6Var.l0();
                        arrayList.remove(i);
                        bo6Var.k0.add(0, tL_chatInviteExported2);
                        bo6Var.n0(l0);
                        return;
                    }
                }
            }
        }
    }

    @Override // r96
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            ol.e3(new w96(this, tLObject, (byte) 27), 200L);
        }
    }
}
