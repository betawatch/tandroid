// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jh7 implements vmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ qv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jh7(oj7 oj7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = oj7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                oj7 oj7Var = (oj7) qv7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    dk.c0(oj7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    oj7Var.getClass();
                    bm.g3(new le7(oj7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                x4d x4dVar = (x4d) qv7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(x4dVar.f, x4dVar.h, x4dVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = x4dVar.getConnectionsManager().getCurrentTime();
                    bm.w1(x4dVar.I);
                    m1d.M0(x4dVar.getParentActivity(), x4dVar.getCurrentAccount(), wallettransaction, new p4d(x4dVar, cVar, this.c, (byte) 1), new n4d(x4dVar, (byte) 4), x4dVar.o0(), null, x4dVar.getResourceProvider());
                    bm.g3(new l4d(x4dVar, (byte) 3), 1000L);
                    break;
                } else {
                    x4dVar.e0.setLoading(false);
                    m41.b0(x4dVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ jh7(x4d x4dVar, String str, boolean z, c cVar, long j) {
        this.d = x4dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
