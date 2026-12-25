// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_editChatDefaultBannedRights;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class co7 implements vwc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ r28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ co7(cq7 cq7Var, long j, e eVar, TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights, boolean z) {
        this.d = cq7Var;
        this.c = j;
        this.e = eVar;
        this.f = tLMethod_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) r28Var;
                e eVar = (e) obj4;
                TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights = (TLMethod_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    el.c0(cq7Var.currentAccount, tL_error, eVar, tLMethod_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    cq7Var.getClass();
                    cn.h3(new xk7(cq7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                kgd kgdVar = (kgd) r28Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(kgdVar.f, kgdVar.h, kgdVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = kgdVar.getConnectionsManager().getCurrentTime();
                    cn.x1(kgdVar.L);
                    ycd.V0(kgdVar.getParentActivity(), kgdVar.getCurrentAccount(), wallettransaction, new cgd(kgdVar, cVar, this.c, (byte) 1), new agd(kgdVar, (byte) 4), kgdVar.v0(), null, kgdVar.getResourceProvider());
                    cn.h3(new yfd(kgdVar, (byte) 3), 1000L);
                    break;
                } else {
                    kgdVar.h0.setLoading(false);
                    b61.b0(kgdVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ co7(kgd kgdVar, String str, boolean z, c cVar, long j) {
        this.d = kgdVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
