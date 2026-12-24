// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fe5 implements fyc {
    public final /* synthetic */ c a;
    public final /* synthetic */ dr1 b;
    public final /* synthetic */ eqa c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ we5 j;

    public /* synthetic */ fe5(c cVar, dr1 dr1Var, eqa eqaVar, fi7 fi7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, we5 we5Var) {
        this.a = cVar;
        this.b = dr1Var;
        this.c = eqaVar;
        this.d = fi7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = we5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // fyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        dr1 dr1Var = this.b;
        eqa eqaVar = this.c;
        fi7 fi7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        we5 we5Var = this.j;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (tLMethod_wallet_sendTransfer == null) {
            dr1Var.run();
            eqaVar.k(fi7Var, null, false);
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
        if (fi7Var != null) {
            TLRPC.MessageAction messageAction = fi7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                fi7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(fi7Var.k);
                eqaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                eqaVar.getNotificationCenter().k(j38.o0, Long.valueOf(fi7.E0(fi7Var.k)), yz6.r(fi7Var));
                wallettransaction.gasless = tLMethod_wallet_sendTransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                tLMethod_wallet_sendTransfer.random_id = j;
                tLMethod_wallet_sendTransfer.user_id = pq7.v1(cVar.a).t1(user);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (we5Var != null) {
                    we5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_sendTransfer, new oc(z ? (byte) 1 : (byte) 0), new qp1(cVar, wallettransaction, eqaVar, fi7Var, dr1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = tLMethod_wallet_sendTransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = tLMethod_wallet_sendTransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = tLMethod_wallet_sendTransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        tLMethod_wallet_sendTransfer.random_id = j;
        tLMethod_wallet_sendTransfer.user_id = pq7.v1(cVar.a).t1(user);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (we5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod_wallet_sendTransfer, new oc(z ? (byte) 1 : (byte) 0), new qp1(cVar, wallettransaction, eqaVar, fi7Var, dr1Var, (byte) 4));
    }
}
