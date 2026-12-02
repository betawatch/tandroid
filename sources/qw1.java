// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw1 implements qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qw1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // qhc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj7;
                boolean[] zArr = (boolean[]) obj6;
                usc uscVar = (usc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.X7;
                bw1 bw1Var = chatActivityEnterView.p6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    uscVar.run();
                    long N2 = chatActivityEnterView.N2(str, new po1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.o6 = num.intValue() == 0;
                    gl.r(bw1Var);
                    gl.e3(bw1Var, N2 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                vhc vhcVar = (vhc) obj6;
                byte[] bArr = (byte[]) obj5;
                r55 r55Var = (r55) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i2 = cVar.a;
                if (tL_error == null) {
                    cVar.C0(walletState);
                    new i65(i2, c.C(), cVar.y()).q(dgc.h(i2).e(), bArr, r55Var, vhcVar);
                    cVar.c0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    vhcVar.a(str2);
                    break;
                }
                break;
            default:
                xzc xzcVar = (xzc) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                vhc vhcVar2 = (vhc) obj3;
                if (!c.b(xzcVar.f, cVar2.y())) {
                    vhcVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.q0(user, str3, 0L, str4, null, xzcVar.e, null, new zv9(xzcVar, vhcVar2, (byte) 24), null);
                    break;
                }
        }
    }
}
