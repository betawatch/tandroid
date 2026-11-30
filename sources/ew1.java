// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew1 implements bfc {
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

    @Override // bfc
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
                fqc fqcVar = (fqc) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                int i = ChatActivityEnterView.X7;
                pv1 pv1Var = chatActivityEnterView.p6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.N0 = System.currentTimeMillis();
                    fqcVar.run();
                    long N2 = chatActivityEnterView.N2(str, new co1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.o6 = num.intValue() == 0;
                    gl.r(pv1Var);
                    gl.e3(pv1Var, N2 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                gfc gfcVar = (gfc) obj6;
                byte[] bArr = (byte[]) obj5;
                z35 z35Var = (z35) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i2 = cVar.a;
                if (tL_error == null) {
                    cVar.z0(walletState);
                    new h45(i2, c.B(), cVar.x()).q(pdc.h(i2).e(), bArr, z35Var, gfcVar);
                    cVar.Z();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    gfcVar.a(str2);
                    break;
                }
                break;
            default:
                hxc hxcVar = (hxc) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                gfc gfcVar2 = (gfc) obj3;
                if (!c.b(hxcVar.f, cVar2.x())) {
                    gfcVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.n0(user, str3, 0L, str4, null, hxcVar.e, null, new tw9(hxcVar, gfcVar2, (byte) 23), null);
                    break;
                }
        }
    }
}
