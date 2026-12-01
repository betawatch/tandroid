// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class an6 implements y86 {
    public final /* synthetic */ jn6 a;

    public an6(jn6 jn6Var) {
        this.a = jn6Var;
    }

    @Override // y86
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.i0(tL_chatInviteExported);
    }

    @Override // y86
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        jn6 jn6Var = this.a;
        ArrayList arrayList = jn6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            jn6Var.e0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        jn6Var.n0(true);
                        return;
                    } else {
                        bn6 k0 = jn6Var.k0();
                        arrayList.remove(i);
                        jn6Var.k0.add(0, tL_chatInviteExported2);
                        jn6Var.m0(k0);
                        return;
                    }
                }
            }
        }
    }

    @Override // y86
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            gl.e3(new d96(this, tLObject, (byte) 27), 200L);
        }
    }
}
