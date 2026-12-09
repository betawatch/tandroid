// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tg7 implements zkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tg7(xi7 xi7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = xi7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) zu7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    dk.c0(xi7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    xi7Var.getClass();
                    bm.g3(new ud7(xi7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                a3d a3dVar = (a3d) zu7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(a3dVar.f, a3dVar.h, a3dVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = a3dVar.getConnectionsManager().getCurrentTime();
                    bm.w1(a3dVar.I);
                    ozc.L0(a3dVar.getParentActivity(), a3dVar.getCurrentAccount(), wallettransaction, new q2d(a3dVar, cVar, this.c, (byte) 1), new o2d(a3dVar, (byte) 4), a3dVar.n0(), null, a3dVar.getResourceProvider());
                    bm.g3(new m2d(a3dVar, (byte) 3), 1000L);
                    break;
                } else {
                    a3dVar.e0.setLoading(false);
                    m41.b0(a3dVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ tg7(a3d a3dVar, String str, boolean z, c cVar, long j) {
        this.d = a3dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
