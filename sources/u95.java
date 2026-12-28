// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u95 implements y7f {
    public final /* synthetic */ c a;
    public final /* synthetic */ mp1 b;
    public final /* synthetic */ vfa c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ qzc i;
    public final /* synthetic */ ma5 j;

    public /* synthetic */ u95(c cVar, mp1 mp1Var, vfa vfaVar, xa7 xa7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, qzc qzcVar, ma5 ma5Var) {
        this.a = cVar;
        this.b = mp1Var;
        this.c = vfaVar;
        this.d = xa7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = qzcVar;
        this.j = ma5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // y7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        mp1 mp1Var = this.b;
        vfa vfaVar = this.c;
        xa7 xa7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        qzc qzcVar = this.i;
        ma5 ma5Var = this.j;
        fce fceVar = (fce) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (fceVar == null) {
            mp1Var.run();
            vfaVar.k(xa7Var, null, false);
            if (str3 == null) {
                str3 = "NULL_ERROR";
            }
            c.o("failed sending: ".concat(str3));
            return;
        }
        if (str2 != null) {
            wallettransaction.comment = str2;
            wallettransaction.comment_encrypted = true;
        }
        if (c.b(cVar.A(), str)) {
            fceVar.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (xa7Var != null) {
            ibc ibcVar = xa7Var.k.action;
            if (ibcVar instanceof ucc) {
                ucc uccVar = (ucc) ibcVar;
                uccVar.comment = str4;
                uccVar.comment_encrypted = z2;
                uccVar.comment_encrypted_preparing = false;
                xa7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(xa7Var.k);
                vfaVar.getMessagesStorage().o1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                vfaVar.getNotificationCenter().k(yv7.o0, Long.valueOf(xa7.E0(xa7Var.k)), ss6.t(xa7Var));
                wallettransaction.gasless = fceVar.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = fceVar.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = fceVar.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                fceVar.random_id = j;
                fceVar.user_id = gj7.w1(cVar.a).u1(qzcVar);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (ma5Var != null) {
                    ma5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fceVar, new lc(z ? (byte) 1 : (byte) 0), new zn1(cVar, wallettransaction, vfaVar, xa7Var, mp1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = fceVar.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = fceVar.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = fceVar.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        fceVar.random_id = j;
        fceVar.user_id = gj7.w1(cVar.a).u1(qzcVar);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (ma5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fceVar, new lc(z ? (byte) 1 : (byte) 0), new zn1(cVar, wallettransaction, vfaVar, xa7Var, mp1Var, (byte) 4));
    }
}
