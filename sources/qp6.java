// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qp6 implements nb6 {
    public final /* synthetic */ zp6 a;

    public qp6(zp6 zp6Var) {
        this.a = zp6Var;
    }

    @Override // nb6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.k0(tL_chatInviteExported);
    }

    @Override // nb6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        zp6 zp6Var = this.a;
        ArrayList arrayList = zp6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            zp6Var.g0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        zp6Var.p0(true);
                        return;
                    } else {
                        rp6 m0 = zp6Var.m0();
                        arrayList.remove(i);
                        zp6Var.k0.add(0, tL_chatInviteExported2);
                        zp6Var.o0(m0);
                        return;
                    }
                }
            }
        }
    }

    @Override // nb6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            am.g3(new jn6((Object) this, (Object) tLObject, (byte) 3), 200L);
        }
    }
}
