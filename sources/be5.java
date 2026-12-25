// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class be5 implements xwc {
    public final /* synthetic */ c a;
    public final /* synthetic */ br1 b;
    public final /* synthetic */ epa c;
    public final /* synthetic */ qh7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ se5 j;

    public /* synthetic */ be5(c cVar, br1 br1Var, epa epaVar, qh7 qh7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, se5 se5Var) {
        this.a = cVar;
        this.b = br1Var;
        this.c = epaVar;
        this.d = qh7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = se5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // xwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        br1 br1Var = this.b;
        epa epaVar = this.c;
        qh7 qh7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        se5 se5Var = this.j;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (tLMethod_wallet_sendTransfer == null) {
            br1Var.run();
            epaVar.k(qh7Var, null, false);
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
        if (qh7Var != null) {
            TLRPC.MessageAction messageAction = qh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                qh7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(qh7Var.k);
                epaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                epaVar.getNotificationCenter().k(v28.o0, Long.valueOf(qh7.E0(qh7Var.k)), jz6.s(qh7Var));
                wallettransaction.gasless = tLMethod_wallet_sendTransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                tLMethod_wallet_sendTransfer.random_id = j;
                tLMethod_wallet_sendTransfer.user_id = cq7.w1(cVar.a).u1(user);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (se5Var != null) {
                    se5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_sendTransfer, new oc(z ? (byte) 1 : (byte) 0), new op1(cVar, wallettransaction, epaVar, qh7Var, br1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = tLMethod_wallet_sendTransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        tLMethod_wallet_sendTransfer.random_id = j;
        tLMethod_wallet_sendTransfer.user_id = cq7.w1(cVar.a).u1(user);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (se5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_sendTransfer, new oc(z ? (byte) 1 : (byte) 0), new op1(cVar, wallettransaction, epaVar, qh7Var, br1Var, (byte) 4));
    }
}
