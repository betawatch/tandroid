// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q85 implements xpc {
    public final /* synthetic */ c a;
    public final /* synthetic */ hp1 b;
    public final /* synthetic */ pia c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ h95 j;

    public /* synthetic */ q85(c cVar, hp1 hp1Var, pia piaVar, fc7 fc7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, h95 h95Var) {
        this.a = cVar;
        this.b = hp1Var;
        this.c = piaVar;
        this.d = fc7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = h95Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // xpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        hp1 hp1Var = this.b;
        pia piaVar = this.c;
        fc7 fc7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        h95 h95Var = this.j;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (tLMethod_wallet_sendTransfer == null) {
            hp1Var.run();
            piaVar.k(fc7Var, null, false);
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
            tLMethod_wallet_sendTransfer.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (fc7Var != null) {
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                fc7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(fc7Var.k);
                piaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                piaVar.getNotificationCenter().k(xw7.o0, Long.valueOf(fc7.E0(fc7Var.k)), ho4.t(fc7Var));
                wallettransaction.gasless = tLMethod_wallet_sendTransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                tLMethod_wallet_sendTransfer.random_id = j;
                tLMethod_wallet_sendTransfer.user_id = pk7.u1(cVar.a).s1(user);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (h95Var != null) {
                    h95Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_sendTransfer, new tc(z ? (byte) 1 : (byte) 0), new tn1(cVar, wallettransaction, piaVar, fc7Var, hp1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = tLMethod_wallet_sendTransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        tLMethod_wallet_sendTransfer.random_id = j;
        tLMethod_wallet_sendTransfer.user_id = pk7.u1(cVar.a).s1(user);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (h95Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_sendTransfer, new tc(z ? (byte) 1 : (byte) 0), new tn1(cVar, wallettransaction, piaVar, fc7Var, hp1Var, (byte) 4));
    }
}
