// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gh7 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ nv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gh7(lj7 lj7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = lj7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) nv7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    dk.c0(lj7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    lj7Var.getClass();
                    bm.g3(new ie7(lj7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                t4d t4dVar = (t4d) nv7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(t4dVar.f, t4dVar.h, t4dVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = t4dVar.getConnectionsManager().getCurrentTime();
                    bm.w1(t4dVar.I);
                    i1d.M0(t4dVar.getParentActivity(), t4dVar.getCurrentAccount(), wallettransaction, new l4d(t4dVar, cVar, this.c, (byte) 1), new j4d(t4dVar, (byte) 4), t4dVar.o0(), null, t4dVar.getResourceProvider());
                    bm.g3(new h4d(t4dVar, (byte) 3), 1000L);
                    break;
                } else {
                    t4dVar.e0.setLoading(false);
                    m41.b0(t4dVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ gh7(t4d t4dVar, String str, boolean z, c cVar, long j) {
        this.d = t4dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
