// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pq6 implements oc6 {
    public final /* synthetic */ yq6 a;

    public pq6(yq6 yq6Var) {
        this.a = yq6Var;
    }

    @Override // oc6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.k0(tL_chatInviteExported);
    }

    @Override // oc6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        yq6 yq6Var = this.a;
        ArrayList arrayList = yq6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            yq6Var.g0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        yq6Var.p0(true);
                        return;
                    } else {
                        qq6 m0 = yq6Var.m0();
                        arrayList.remove(i);
                        yq6Var.k0.add(0, tL_chatInviteExported2);
                        yq6Var.o0(m0);
                        return;
                    }
                }
            }
        }
    }

    @Override // oc6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            bm.g3(new qo6((Object) this, (Object) tLObject, (byte) 2), 200L);
        }
    }
}
