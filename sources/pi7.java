// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_editChatDefaultBannedRights;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pi7 implements vpc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ tw7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pi7(pk7 pk7Var, long j, e eVar, TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights, boolean z) {
        this.d = pk7Var;
        this.c = j;
        this.e = eVar;
        this.f = tLMethod_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) tw7Var;
                e eVar = (e) obj4;
                TLMethod_messages_editChatDefaultBannedRights tLMethod_messages_editChatDefaultBannedRights = (TLMethod_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    dk.c0(pk7Var.currentAccount, tL_error, eVar, tLMethod_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    pk7Var.getClass();
                    bm.h3(new mf7(pk7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                e8d e8dVar = (e8d) tw7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(e8dVar.f, e8dVar.h, e8dVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = e8dVar.getConnectionsManager().getCurrentTime();
                    bm.x1(e8dVar.I);
                    s4d.M0(e8dVar.getParentActivity(), e8dVar.getCurrentAccount(), wallettransaction, new v7d(e8dVar, cVar, this.c, (byte) 1), new t7d(e8dVar, (byte) 4), e8dVar.n0(), null, e8dVar.getResourceProvider());
                    bm.h3(new r7d(e8dVar, (byte) 3), 1000L);
                    break;
                } else {
                    e8dVar.e0.setLoading(false);
                    j41.b0(e8dVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ pi7(e8d e8dVar, String str, boolean z, c cVar, long j) {
        this.d = e8dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
