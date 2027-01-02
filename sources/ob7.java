// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ob7 implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ob7(rd7 rd7Var, long j, e eVar, w8e w8eVar, boolean z) {
        this.d = rd7Var;
        this.c = j;
        this.e = eVar;
        this.f = w8eVar;
        this.b = z;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) fq7Var;
                e eVar = (e) obj4;
                w8e w8eVar = (w8e) obj3;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar != null) {
                    sk.c0(rd7Var.currentAccount, bvbVar, eVar, w8eVar, Boolean.valueOf(z));
                    break;
                } else {
                    rd7Var.getClass();
                    pm.i3(new u77(rd7Var, this.c, (byte) 21), 1000L);
                    break;
                }
            default:
                b3g b3gVar = (b3g) fq7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.i(b3gVar.f, b3gVar.h, b3gVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = b3gVar.getConnectionsManager().getCurrentTime();
                    pm.x1(b3gVar.L);
                    szf.V0(b3gVar.getParentActivity(), b3gVar.getCurrentAccount(), wallettransaction, new t2g(b3gVar, cVar, this.c, (byte) 1), new r2g(b3gVar, (byte) 4), b3gVar.v0(), null, b3gVar.getResourceProvider());
                    pm.i3(new p2g(b3gVar, (byte) 3), 1000L);
                    break;
                } else {
                    b3gVar.h0.setLoading(false);
                    d41.b0(b3gVar).g0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ ob7(b3g b3gVar, String str, boolean z, c cVar, long j) {
        this.d = b3gVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
