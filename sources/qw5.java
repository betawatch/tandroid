// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qw5 implements s96 {
    public final /* synthetic */ rw5 a;

    public qw5(rw5 rw5Var) {
        this.a = rw5Var;
    }

    @Override // s96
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
            tL_channelAdminLogEvent.user_id = ygc.h(xg1Var.getAccountInstance().a).n;
            i = ((e) xg1Var).currentAccount;
            if (new t87(i, tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
                xg1Var.O0();
                xg1Var.F.f();
                xg1Var.Y0();
            }
        }
    }

    @Override // s96
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // s96
    public final void c(TLObject tLObject) {
    }
}
