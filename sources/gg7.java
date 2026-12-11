// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gg7 implements qkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ nu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gg7(li7 li7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = li7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                li7 li7Var = (li7) nu7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    ck.c0(li7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    li7Var.getClass();
                    am.g3(new id7(li7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                p2d p2dVar = (p2d) nu7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(p2dVar.f, p2dVar.h, p2dVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = p2dVar.getConnectionsManager().getCurrentTime();
                    am.w1(p2dVar.I);
                    hzc.M0(p2dVar.getParentActivity(), p2dVar.getCurrentAccount(), wallettransaction, new g2d(p2dVar, cVar, this.c, (byte) 1), new e2d(p2dVar, (byte) 4), p2dVar.o0(), null, p2dVar.getResourceProvider());
                    am.g3(new c2d(p2dVar, (byte) 3), 1000L);
                    break;
                } else {
                    p2dVar.e0.setLoading(false);
                    m41.b0(p2dVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ gg7(p2d p2dVar, String str, boolean z, c cVar, long j) {
        this.d = p2dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
