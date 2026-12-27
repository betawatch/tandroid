// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j56 implements ti6 {
    public final /* synthetic */ k56 a;

    public j56(k56 k56Var) {
        this.a = k56Var;
    }

    @Override // ti6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        ji1 ji1Var = this.a.a.c.c2;
        if (ji1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            ti1 ti1Var = ji1Var.a;
            tL_channelAdminLogEvent.user_id = aee.h(ti1Var.getAccountInstance().a).n;
            i = ((e) ti1Var).currentAccount;
            if (new hh7(i, tL_channelAdminLogEvent, ti1Var.s0, ti1Var.r0, ti1Var.f, ti1Var.X, true).U != wd2.y) {
                ti1Var.W0();
                ti1Var.I.f();
                ti1Var.g1();
            }
        }
    }

    @Override // ti6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override // ti6
    public final void c(TLObject tLObject) {
    }
}
