// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cm6 implements b86 {
    public final /* synthetic */ lm6 a;

    public cm6(lm6 lm6Var) {
        this.a = lm6Var;
    }

    @Override // b86
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.i0(tL_chatInviteExported);
    }

    @Override // b86
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        lm6 lm6Var = this.a;
        ArrayList arrayList = lm6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            lm6Var.e0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        lm6Var.n0(true);
                        return;
                    } else {
                        dm6 k0 = lm6Var.k0();
                        arrayList.remove(i);
                        lm6Var.k0.add(0, tL_chatInviteExported2);
                        lm6Var.m0(k0);
                        return;
                    }
                }
            }
        }
    }

    @Override // b86
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            hl.e3(new f66(this, tLObject, (byte) 28), 200L);
        }
    }
}
