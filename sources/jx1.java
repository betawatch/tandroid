// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jx1 implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jx1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // umc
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
                zxc zxcVar = (zxc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.U7;
                vw1 vw1Var = chatActivityEnterView.o6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    zxcVar.run();
                    long K2 = chatActivityEnterView.K2(str, new kp1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.n6 = num.intValue() == 0;
                    bm.r(vw1Var);
                    bm.g3(vw1Var, K2 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                zmc zmcVar = (zmc) obj6;
                byte[] bArr = (byte[]) obj5;
                z85 z85Var = (z85) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i2 = cVar.a;
                if (tL_error == null) {
                    cVar.D0(walletState);
                    new q95(i2, c.C(), cVar.y()).q(glc.h(i2).e(), bArr, z85Var, zmcVar);
                    cVar.c0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    zmcVar.a(str2);
                    break;
                }
                break;
            default:
                d5d d5dVar = (d5d) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                zmc zmcVar2 = (zmc) obj3;
                if (!c.b(d5dVar.f, cVar2.y())) {
                    zmcVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.r0(user, str3, 0L, str4, null, d5dVar.e, null, new uo9(d5dVar, zmcVar2, (byte) 27), null);
                    break;
                }
        }
    }
}
