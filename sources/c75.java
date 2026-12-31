// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class c75 implements tjf {
    public final /* synthetic */ c a;
    public final /* synthetic */ wo1 b;
    public final /* synthetic */ hba c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ s8d i;
    public final /* synthetic */ t75 j;

    public /* synthetic */ c75(c cVar, wo1 wo1Var, hba hbaVar, z77 z77Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, s8d s8dVar, t75 t75Var) {
        this.a = cVar;
        this.b = wo1Var;
        this.c = hbaVar;
        this.d = z77Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = s8dVar;
        this.j = t75Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // tjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        wo1 wo1Var = this.b;
        hba hbaVar = this.c;
        z77 z77Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        s8d s8dVar = this.i;
        t75 t75Var = this.j;
        coe coeVar = (coe) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (coeVar == null) {
            wo1Var.run();
            hbaVar.k(z77Var, null, false);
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
            coeVar.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (z77Var != null) {
            gac gacVar = z77Var.k.action;
            if (gacVar instanceof xbc) {
                xbc xbcVar = (xbc) gacVar;
                xbcVar.comment = str4;
                xbcVar.comment_encrypted = z2;
                xbcVar.comment_encrypted_preparing = false;
                z77Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(z77Var.k);
                hbaVar.getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                hbaVar.getNotificationCenter().k(ws7.o0, Long.valueOf(z77.E0(z77Var.k)), zo6.t(z77Var));
                wallettransaction.gasless = coeVar.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = coeVar.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = coeVar.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                coeVar.random_id = j;
                coeVar.user_id = gg7.w1(cVar.a).u1(s8dVar);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (t75Var != null) {
                    t75Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(coeVar, new mc(z ? (byte) 1 : (byte) 0), new bn1(cVar, wallettransaction, hbaVar, z77Var, wo1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = coeVar.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = coeVar.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = coeVar.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        coeVar.random_id = j;
        coeVar.user_id = gg7.w1(cVar.a).u1(s8dVar);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (t75Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(coeVar, new mc(z ? (byte) 1 : (byte) 0), new bn1(cVar, wallettransaction, hbaVar, z77Var, wo1Var, (byte) 4));
    }
}
