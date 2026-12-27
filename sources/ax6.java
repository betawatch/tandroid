// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ax6 implements vi6 {
    public final /* synthetic */ jx6 a;

    public ax6(jx6 jx6Var) {
        this.a = jx6Var;
    }

    @Override // vi6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.r0(tL_chatInviteExported);
    }

    @Override // vi6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        jx6 jx6Var = this.a;
        ArrayList arrayList = jx6Var.m0;
        if (tLObject instanceof slc) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ((slc) tLObject).invite;
            jx6Var.n0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        jx6Var.w0(true);
                        return;
                    } else {
                        bx6 t0 = jx6Var.t0();
                        arrayList.remove(i);
                        jx6Var.n0.add(0, tL_chatInviteExported2);
                        jx6Var.v0(t0);
                        return;
                    }
                }
            }
        }
    }

    @Override // vi6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            an.i3(new dt6((Object) this, (Object) tLObject, (byte) 11), 200L);
        }
    }
}
