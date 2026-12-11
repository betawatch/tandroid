// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class n75 implements skc {
    public final /* synthetic */ c a;
    public final /* synthetic */ lp1 b;
    public final /* synthetic */ ifa c;
    public final /* synthetic */ ca7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ e85 j;

    public /* synthetic */ n75(c cVar, lp1 lp1Var, ifa ifaVar, ca7 ca7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, e85 e85Var) {
        this.a = cVar;
        this.b = lp1Var;
        this.c = ifaVar;
        this.d = ca7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = e85Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // skc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        lp1 lp1Var = this.b;
        ifa ifaVar = this.c;
        ca7 ca7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        e85 e85Var = this.j;
        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (sendtransfer == null) {
            lp1Var.run();
            ifaVar.k(ca7Var, null, false);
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
        if (c.b(cVar.y(), str)) {
            sendtransfer.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (ca7Var != null) {
            TLRPC.MessageAction messageAction = ca7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                ca7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ca7Var.k);
                ifaVar.getMessagesStorage().l1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                ifaVar.getNotificationCenter().k(ru7.o0, Long.valueOf(ca7.B0(ca7Var.k)), ah4.t(ca7Var));
                wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                sendtransfer.random_id = j;
                sendtransfer.user_id = li7.s1(cVar.a).q1(user);
                cVar.d0();
                c.S("prepared sendTransfer, sending");
                if (e85Var != null) {
                    e85Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new sc(z ? (byte) 1 : (byte) 0), new yn1(cVar, wallettransaction, ifaVar, ca7Var, lp1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        sendtransfer.random_id = j;
        sendtransfer.user_id = li7.s1(cVar.a).q1(user);
        cVar.d0();
        c.S("prepared sendTransfer, sending");
        if (e85Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new sc(z ? (byte) 1 : (byte) 0), new yn1(cVar, wallettransaction, ifaVar, ca7Var, lp1Var, (byte) 4));
    }
}
