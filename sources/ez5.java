// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ez5 implements lc6 {
    public final /* synthetic */ fz5 a;

    public ez5(fz5 fz5Var) {
        this.a = fz5Var;
    }

    @Override // lc6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        yg1 yg1Var = this.a.a.c.Z1;
        if (yg1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            ih1 ih1Var = yg1Var.a;
            tL_channelAdminLogEvent.user_id = dlc.h(ih1Var.getAccountInstance().a).n;
            i = ((e) ih1Var).currentAccount;
            if (new ab7(i, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
                ih1Var.P0();
                ih1Var.F.f();
                ih1Var.Z0();
            }
        }
    }

    @Override // lc6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // lc6
    public final void c(TLObject tLObject) {
    }
}
