// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e45 implements mfc {
    public final /* synthetic */ c a;
    public final /* synthetic */ bp1 b;
    public final /* synthetic */ jaa c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ t45 j;

    public /* synthetic */ e45(c cVar, bp1 bp1Var, jaa jaaVar, s67 s67Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, t45 t45Var) {
        this.a = cVar;
        this.b = bp1Var;
        this.c = jaaVar;
        this.d = s67Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = t45Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // mfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        bp1 bp1Var = this.b;
        jaa jaaVar = this.c;
        s67 s67Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        t45 t45Var = this.j;
        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (sendtransfer == null) {
            bp1Var.run();
            jaaVar.k(s67Var, null, false);
            if (str3 == null) {
                str3 = "NULL_ERROR";
            }
            c.m("failed sending: ".concat(str3));
            return;
        }
        if (str2 != null) {
            wallettransaction.comment = str2;
            wallettransaction.comment_encrypted = true;
        }
        if (c.b(cVar.x(), str)) {
            sendtransfer.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (s67Var != null) {
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                s67Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(s67Var.k);
                jaaVar.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                jaaVar.getNotificationCenter().k(op7.m0, Long.valueOf(s67.B0(s67Var.k)), te4.t(s67Var));
                wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                bVar.k();
                bVar.i();
                sendtransfer.random_id = j;
                sendtransfer.user_id = ye7.t1(cVar.a).r1(user);
                cVar.a0();
                c.P("prepared sendTransfer, sending");
                if (t45Var != null) {
                    t45Var.k = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new lc(z ? (byte) 1 : (byte) 0), new pn1(cVar, wallettransaction, jaaVar, s67Var, bp1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
        bVar.k();
        bVar.i();
        sendtransfer.random_id = j;
        sendtransfer.user_id = ye7.t1(cVar.a).r1(user);
        cVar.a0();
        c.P("prepared sendTransfer, sending");
        if (t45Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new lc(z ? (byte) 1 : (byte) 0), new pn1(cVar, wallettransaction, jaaVar, s67Var, bp1Var, (byte) 4));
    }
}
