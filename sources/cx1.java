// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cx1 implements xpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cx1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // xpc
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
                i1d i1dVar = (i1d) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.V7;
                ow1 ow1Var = chatActivityEnterView.o6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    i1dVar.run();
                    long L2 = chatActivityEnterView.L2(str, new hp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.n6 = num.intValue() == 0;
                    bm.r(ow1Var);
                    bm.h3(ow1Var, L2 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                cqc cqcVar = (cqc) obj6;
                byte[] bArr = (byte[]) obj5;
                j95 j95Var = (j95) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i2 = cVar.a;
                if (tL_error == null) {
                    cVar.G0(walletState);
                    new y95(i2, c.E(), cVar.A()).q(znc.h(i2).e(), bArr, j95Var, cqcVar);
                    cVar.f0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    cqcVar.a(str2);
                    break;
                }
                break;
            default:
                m8d m8dVar = (m8d) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                cqc cqcVar2 = (cqc) obj3;
                if (!c.b(m8dVar.f, cVar2.A())) {
                    cqcVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.u0(user, str3, 0L, str4, null, m8dVar.e, null, new a7d(m8dVar, cqcVar2, (byte) 2), null);
                    break;
                }
        }
    }
}
