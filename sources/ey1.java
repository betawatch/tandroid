// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ey1 implements tvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ey1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // tvc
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
                k8d k8dVar = (k8d) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                float f = ChatActivityEnterView.j9;
                ox1 ox1Var = chatActivityEnterView.r6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.Q0 = System.currentTimeMillis();
                    k8dVar.run();
                    long j3 = chatActivityEnterView.j3(str, new eq1((Object) chatActivityEnterView, (Object) bool, (Object) num, (Object) num2, (byte) 4));
                    chatActivityEnterView.q6 = num.intValue() == 0;
                    cm.r(ox1Var);
                    cm.g3(ox1Var, j3 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                yvc yvcVar = (yvc) obj6;
                byte[] bArr = (byte[]) obj5;
                pd5 pd5Var = (pd5) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i = cVar.a;
                if (tL_error == null) {
                    cVar.D0(walletState);
                    new ge5(i, c.C(), cVar.y()).q(ztc.h(i).e(), bArr, pd5Var, yvcVar);
                    cVar.c0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    yvcVar.a(str2);
                    break;
                }
                break;
            default:
                nfd nfdVar = (nfd) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                yvc yvcVar2 = (yvc) obj3;
                if (!c.b(nfdVar.f, cVar2.y())) {
                    yvcVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.r0(user, str3, 0L, str4, null, nfdVar.e, null, new tv9(nfdVar, yvcVar2, (byte) 27), null);
                    break;
                }
        }
    }
}
