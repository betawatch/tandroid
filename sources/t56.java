// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t56 implements bj6 {
    public final /* synthetic */ u56 a;

    public t56(u56 u56Var) {
        this.a = u56Var;
    }

    @Override // bj6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        qi1 qi1Var = this.a.a.c.c2;
        if (qi1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            aj1 aj1Var = qi1Var.a;
            tL_channelAdminLogEvent.user_id = hwc.h(aj1Var.getAccountInstance().a).n;
            i = ((e) aj1Var).currentAccount;
            if (new fi7(i, tL_channelAdminLogEvent, aj1Var.s0, aj1Var.r0, aj1Var.f, aj1Var.X, true).U != fe2.y) {
                aj1Var.W0();
                aj1Var.I.f();
                aj1Var.g1();
            }
        }
    }

    @Override // bj6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // bj6
    public final void c(TLObject tLObject) {
    }
}
