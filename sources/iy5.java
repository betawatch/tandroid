// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iy5 implements ob6 {
    public final /* synthetic */ jy5 a;

    public iy5(jy5 jy5Var) {
        this.a = jy5Var;
    }

    @Override // ob6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        wg1 wg1Var = this.a.a.c.Z1;
        if (wg1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            hh1 hh1Var = wg1Var.a;
            tL_channelAdminLogEvent.user_id = njc.h(hh1Var.getAccountInstance().a).n;
            i = ((e) hh1Var).currentAccount;
            if (new pa7(i, tL_channelAdminLogEvent, hh1Var.p0, hh1Var.o0, hh1Var.f, hh1Var.U, true).U >= 0) {
                hh1Var.O0();
                hh1Var.F.f();
                hh1Var.Y0();
            }
        }
    }

    @Override // ob6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // ob6
    public final void c(TLObject tLObject) {
    }
}
