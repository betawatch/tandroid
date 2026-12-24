// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_editChatDefaultBannedRights;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class po7 implements dyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ f38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ po7(pq7 pq7Var, long j, e eVar, TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights, boolean z) {
        this.d = pq7Var;
        this.c = j;
        this.e = eVar;
        this.f = tLMethod_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) f38Var;
                e eVar = (e) obj4;
                TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights = (TLMethod_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    el.c0(pq7Var.currentAccount, tL_error, eVar, tLMethod_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    pq7Var.getClass();
                    cn.h3(new nl7(pq7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                thd thdVar = (thd) f38Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(thdVar.f, thdVar.h, thdVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = thdVar.getConnectionsManager().getCurrentTime();
                    cn.x1(thdVar.L);
                    ied.T0(thdVar.getParentActivity(), thdVar.getCurrentAccount(), wallettransaction, new khd(thdVar, cVar, this.c, (byte) 1), new ihd(thdVar, (byte) 4), thdVar.u0(), null, thdVar.getResourceProvider());
                    cn.h3(new ghd(thdVar, (byte) 3), 1000L);
                    break;
                } else {
                    thdVar.h0.setLoading(false);
                    d61.b0(thdVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ po7(thd thdVar, String str, boolean z, c cVar, long j) {
        this.d = thdVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
