// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j35 implements bfc {
    public final /* synthetic */ c a;
    public final /* synthetic */ co1 b;
    public final /* synthetic */ eaa c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ x35 j;

    public /* synthetic */ j35(c cVar, co1 co1Var, eaa eaaVar, y57 y57Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, x35 x35Var) {
        this.a = cVar;
        this.b = co1Var;
        this.c = eaaVar;
        this.d = y57Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = x35Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // bfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        co1 co1Var = this.b;
        eaa eaaVar = this.c;
        y57 y57Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        x35 x35Var = this.j;
        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (sendtransfer == null) {
            co1Var.run();
            eaaVar.k(y57Var, null, false);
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
        if (y57Var != null) {
            TLRPC.MessageAction messageAction = y57Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                y57Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(y57Var.k);
                eaaVar.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                eaaVar.getNotificationCenter().k(ep7.m0, Long.valueOf(y57.B0(y57Var.k)), me4.t(y57Var));
                wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                bVar.k();
                bVar.i();
                sendtransfer.random_id = j;
                sendtransfer.user_id = ce7.s1(cVar.a).q1(user);
                cVar.a0();
                c.P("prepared sendTransfer, sending");
                if (x35Var != null) {
                    x35Var.k = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new hc(z ? (byte) 1 : (byte) 0), new rm1(cVar, wallettransaction, eaaVar, y57Var, co1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
        bVar.k();
        bVar.i();
        sendtransfer.random_id = j;
        sendtransfer.user_id = ce7.s1(cVar.a).q1(user);
        cVar.a0();
        c.P("prepared sendTransfer, sending");
        if (x35Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new hc(z ? (byte) 1 : (byte) 0), new rm1(cVar, wallettransaction, eaaVar, y57Var, co1Var, (byte) 4));
    }
}
