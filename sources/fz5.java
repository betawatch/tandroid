// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fz5 implements mc6 {
    public final /* synthetic */ gz5 a;

    public fz5(gz5 gz5Var) {
        this.a = gz5Var;
    }

    @Override // mc6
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
            tL_channelAdminLogEvent.user_id = glc.h(ih1Var.getAccountInstance().a).n;
            i = ((e) ih1Var).currentAccount;
            if (new bb7(i, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
                ih1Var.P0();
                ih1Var.F.f();
                ih1Var.Z0();
            }
        }
    }

    @Override // mc6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // mc6
    public final void c(TLObject tLObject) {
    }
}
