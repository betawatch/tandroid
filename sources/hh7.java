// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hh7 implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ uv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hh7(gj7 gj7Var, long j, e eVar, vwd vwdVar, boolean z) {
        this.d = gj7Var;
        this.c = j;
        this.e = eVar;
        this.f = vwdVar;
        this.b = z;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) uv7Var;
                e eVar = (e) obj4;
                vwd vwdVar = (vwd) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    qk.c0(gj7Var.currentAccount, tL_error, eVar, vwdVar, Boolean.valueOf(z));
                    break;
                } else {
                    gj7Var.getClass();
                    nm.i3(new fh7(gj7Var, this.c, (byte) 20), 1000L);
                    break;
                }
            default:
                nrf nrfVar = (nrf) uv7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(nrfVar.f, nrfVar.h, nrfVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = nrfVar.getConnectionsManager().getCurrentTime();
                    nm.x1(nrfVar.L);
                    cof.V0(nrfVar.getParentActivity(), nrfVar.getCurrentAccount(), wallettransaction, new frf(nrfVar, cVar, this.c, (byte) 1), new drf(nrfVar, (byte) 4), nrfVar.v0(), null, nrfVar.getResourceProvider());
                    nm.i3(new brf(nrfVar, (byte) 3), 1000L);
                    break;
                } else {
                    nrfVar.h0.setLoading(false);
                    u41.b0(nrfVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ hh7(nrf nrfVar, String str, boolean z, c cVar, long j) {
        this.d = nrfVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
