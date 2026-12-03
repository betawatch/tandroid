// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tn6 implements s96 {
    public final /* synthetic */ co6 a;

    public tn6(co6 co6Var) {
        this.a = co6Var;
    }

    @Override // s96
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override // s96
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        co6 co6Var = this.a;
        ArrayList arrayList = co6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            co6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        co6Var.o0(true);
                        return;
                    } else {
                        un6 l0 = co6Var.l0();
                        arrayList.remove(i);
                        co6Var.k0.add(0, tL_chatInviteExported2);
                        co6Var.n0(l0);
                        return;
                    }
                }
            }
        }
    }

    @Override // s96
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            ol.e3(new x96(this, tLObject, (byte) 27), 200L);
        }
    }
}
