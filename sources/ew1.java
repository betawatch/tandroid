// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew1 implements igc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ew1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // igc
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
                prc prcVar = (prc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.X7;
                pv1 pv1Var = chatActivityEnterView.p6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    prcVar.run();
                    long N2 = chatActivityEnterView.N2(str, new co1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.o6 = num.intValue() == 0;
                    hl.r(pv1Var);
                    hl.e3(pv1Var, N2 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                ngc ngcVar = (ngc) obj6;
                byte[] bArr = (byte[]) obj5;
                u45 u45Var = (u45) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i2 = cVar.a;
                if (tL_error == null) {
                    cVar.C0(walletState);
                    new l55(i2, c.C(), cVar.y()).q(wec.h(i2).e(), bArr, u45Var, ngcVar);
                    cVar.c0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    ngcVar.a(str2);
                    break;
                }
                break;
            default:
                syc sycVar = (syc) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                ngc ngcVar2 = (ngc) obj3;
                if (!c.b(sycVar.f, cVar2.y())) {
                    ngcVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.q0(user, str3, 0L, str4, null, sycVar.e, null, new wu9(sycVar, ngcVar2, (byte) 24), null);
                    break;
                }
        }
    }
}
