// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fe7 implements ohc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ kr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fe7(fg7 fg7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = fg7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) kr7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    ij.c0(fg7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    fg7Var.getClass();
                    gl.e3(new db7(fg7Var, this.c, (byte) 18), 1000L);
                    break;
                }
            default:
                pzc pzcVar = (pzc) kr7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(pzcVar.f, pzcVar.h, pzcVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = pzcVar.getConnectionsManager().getCurrentTime();
                    gl.u1(pzcVar.I);
                    dwc.L0(pzcVar.getParentActivity(), pzcVar.getCurrentAccount(), wallettransaction, new gzc(pzcVar, cVar, this.c, (byte) 1), new ezc(pzcVar, (byte) 4), pzcVar.n0(), null, pzcVar.getResourceProvider());
                    gl.e3(new czc(pzcVar, (byte) 3), 1000L);
                    break;
                } else {
                    pzcVar.e0.setLoading(false);
                    p31.b0(pzcVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ fe7(pzc pzcVar, String str, boolean z, c cVar, long j) {
        this.d = pzcVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
