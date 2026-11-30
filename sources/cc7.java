// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cc7 implements zec {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ap7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cc7(ce7 ce7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ce7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ce7 ce7Var = (ce7) ap7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    ij.c0(ce7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    ce7Var.getClass();
                    gl.e3(new a97(ce7Var, this.c, (byte) 18), 1000L);
                    break;
                }
            default:
                zwc zwcVar = (zwc) ap7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(zwcVar.f, zwcVar.h, zwcVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = zwcVar.getConnectionsManager().getCurrentTime();
                    gl.u1(zwcVar.I);
                    otc.H0(zwcVar.getParentActivity(), zwcVar.getCurrentAccount(), wallettransaction, new pwc(zwcVar, cVar, this.c, (byte) 1), new nwc(zwcVar, (byte) 4), zwcVar.l0(), null, zwcVar.getResourceProvider());
                    gl.e3(new lwc(zwcVar, (byte) 3), 1000L);
                    break;
                } else {
                    zwcVar.e0.setLoading(false);
                    e31.b0(zwcVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ cc7(zwc zwcVar, String str, boolean z, c cVar, long j) {
        this.d = zwcVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
