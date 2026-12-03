// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pw5 implements r96 {
    public final /* synthetic */ qw5 a;

    public pw5(qw5 qw5Var) {
        this.a = qw5Var;
    }

    @Override // r96
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        mg1 mg1Var = this.a.a.c.Z1;
        if (mg1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            xg1 xg1Var = mg1Var.a;
            tL_channelAdminLogEvent.user_id = xgc.h(xg1Var.getAccountInstance().a).n;
            i = ((e) xg1Var).currentAccount;
            if (new s87(i, tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
                xg1Var.O0();
                xg1Var.F.f();
                xg1Var.Y0();
            }
        }
    }

    @Override // r96
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // r96
    public final void c(TLObject tLObject) {
    }
}
