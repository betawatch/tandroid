// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fr6 implements ad6 {
    public final /* synthetic */ or6 a;

    public fr6(or6 or6Var) {
        this.a = or6Var;
    }

    @Override // ad6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.j0(tL_chatInviteExported);
    }

    @Override // ad6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        or6 or6Var = this.a;
        ArrayList arrayList = or6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            or6Var.f0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        or6Var.p0(true);
                        return;
                    } else {
                        gr6 l0 = or6Var.l0();
                        arrayList.remove(i);
                        or6Var.k0.add(0, tL_chatInviteExported2);
                        or6Var.n0(l0);
                        return;
                    }
                }
            }
        }
    }

    @Override // ad6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            bm.h3(new xo6((Object) this, (Object) tLObject, (byte) 3), 200L);
        }
    }
}
