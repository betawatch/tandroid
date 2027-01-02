// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g55 implements sjf {
    public final /* synthetic */ c a;
    public final /* synthetic */ po1 b;
    public final /* synthetic */ u6a c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ w8d i;
    public final /* synthetic */ x55 j;

    public /* synthetic */ g55(c cVar, po1 po1Var, u6a u6aVar, n57 n57Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, w8d w8dVar, x55 x55Var) {
        this.a = cVar;
        this.b = po1Var;
        this.c = u6aVar;
        this.d = n57Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = w8dVar;
        this.j = x55Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // sjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        po1 po1Var = this.b;
        u6a u6aVar = this.c;
        n57 n57Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        w8d w8dVar = this.i;
        x55 x55Var = this.j;
        joe joeVar = (joe) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (joeVar == null) {
            po1Var.run();
            u6aVar.k(n57Var, null, false);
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
            joeVar.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (n57Var != null) {
            b9c b9cVar = n57Var.k.action;
            if (b9cVar instanceof rac) {
                rac racVar = (rac) b9cVar;
                racVar.comment = str4;
                racVar.comment_encrypted = z2;
                racVar.comment_encrypted_preparing = false;
                n57Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(n57Var.k);
                u6aVar.getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                u6aVar.getNotificationCenter().k(jq7.o0, Long.valueOf(n57.E0(n57Var.k)), tm6.u(n57Var));
                wallettransaction.gasless = joeVar.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = joeVar.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = joeVar.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                joeVar.random_id = j;
                joeVar.user_id = rd7.w1(cVar.a).u1(w8dVar);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (x55Var != null) {
                    x55Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(joeVar, new mc(z ? (byte) 1 : (byte) 0), new um1(cVar, wallettransaction, u6aVar, n57Var, po1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = joeVar.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = joeVar.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = joeVar.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        joeVar.random_id = j;
        joeVar.user_id = rd7.w1(cVar.a).u1(w8dVar);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (x55Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(joeVar, new mc(z ? (byte) 1 : (byte) 0), new um1(cVar, wallettransaction, u6aVar, n57Var, po1Var, (byte) 4));
    }
}
