// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class j65 implements hkc {
    public final /* synthetic */ c a;
    public final /* synthetic */ jp1 b;
    public final /* synthetic */ vea c;
    public final /* synthetic */ k97 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ z65 j;

    public /* synthetic */ j65(c cVar, jp1 jp1Var, vea veaVar, k97 k97Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, z65 z65Var) {
        this.a = cVar;
        this.b = jp1Var;
        this.c = veaVar;
        this.d = k97Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = z65Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // hkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        jp1 jp1Var = this.b;
        vea veaVar = this.c;
        k97 k97Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        z65 z65Var = this.j;
        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (sendtransfer == null) {
            jp1Var.run();
            veaVar.k(k97Var, null, false);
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
        if (k97Var != null) {
            TLRPC.MessageAction messageAction = k97Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                k97Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(k97Var.k);
                veaVar.getMessagesStorage().l1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                veaVar.getNotificationCenter().k(yt7.o0, Long.valueOf(k97.B0(k97Var.k)), xg4.t(k97Var));
                wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                sendtransfer.random_id = j;
                sendtransfer.user_id = qh7.s1(cVar.a).q1(user);
                cVar.d0();
                c.S("prepared sendTransfer, sending");
                if (z65Var != null) {
                    z65Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new sc(z ? (byte) 1 : (byte) 0), new wn1(cVar, wallettransaction, veaVar, k97Var, jp1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        sendtransfer.random_id = j;
        sendtransfer.user_id = qh7.s1(cVar.a).q1(user);
        cVar.d0();
        c.S("prepared sendTransfer, sending");
        if (z65Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new sc(z ? (byte) 1 : (byte) 0), new wn1(cVar, wallettransaction, veaVar, k97Var, jp1Var, (byte) 4));
    }
}
