// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ut5 implements x66 {
    public final /* synthetic */ vt5 a;

    public ut5(vt5 vt5Var) {
        this.a = vt5Var;
    }

    @Override // x66
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        nf1 nf1Var = this.a.a.c.d2;
        if (nf1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            yf1 yf1Var = nf1Var.a;
            tL_channelAdminLogEvent.user_id = pdc.h(yf1Var.getAccountInstance().a).n;
            i = ((e) yf1Var).currentAccount;
            if (new y57(i, tL_channelAdminLogEvent, yf1Var.p0, yf1Var.o0, yf1Var.f, yf1Var.U, true).U >= 0) {
                yf1Var.N0();
                yf1Var.F.f();
                yf1Var.X0();
            }
        }
    }

    @Override // x66
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // x66
    public final void c(TLObject tLObject) {
    }
}
