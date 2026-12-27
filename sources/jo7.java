// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jo7 implements jhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ a38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jo7(kq7 kq7Var, long j, e eVar, t4d t4dVar, boolean z) {
        this.d = kq7Var;
        this.c = j;
        this.e = eVar;
        this.f = t4dVar;
        this.b = z;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) a38Var;
                e eVar = (e) obj4;
                t4d t4dVar = (t4d) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    dl.c0(kq7Var.currentAccount, tL_error, eVar, t4dVar, Boolean.valueOf(z));
                    break;
                } else {
                    kq7Var.getClass();
                    an.i3(new bl7(kq7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                c1f c1fVar = (c1f) a38Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(c1fVar.f, c1fVar.h, c1fVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = c1fVar.getConnectionsManager().getCurrentTime();
                    an.x1(c1fVar.L);
                    pxe.V0(c1fVar.getParentActivity(), c1fVar.getCurrentAccount(), wallettransaction, new s0f(c1fVar, cVar, this.c, (byte) 1), new q0f(c1fVar, (byte) 4), c1fVar.v0(), null, c1fVar.getResourceProvider());
                    an.i3(new o0f(c1fVar, (byte) 3), 1000L);
                    break;
                } else {
                    c1fVar.h0.setLoading(false);
                    x51.b0(c1fVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ jo7(c1f c1fVar, String str, boolean z, c cVar, long j) {
        this.d = c1fVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
