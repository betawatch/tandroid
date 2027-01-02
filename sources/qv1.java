// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qv1 implements sjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qv1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // sjf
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
                kwf kwfVar = (kwf) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                float f = ChatActivityEnterView.s9;
                xu1 xu1Var = chatActivityEnterView.r6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.Q0 = System.currentTimeMillis();
                    kwfVar.run();
                    long r3 = chatActivityEnterView.r3(str, new po1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.q6 = num.intValue() == 0;
                    pm.r(xu1Var);
                    pm.i3(xu1Var, r3 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                xjf xjfVar = (xjf) obj6;
                byte[] bArr = (byte[]) obj5;
                z55 z55Var = (z55) obj4;
                ecd ecdVar = (ecd) obj;
                bvb bvbVar = (bvb) obj2;
                int i = cVar.a;
                if (bvbVar == null) {
                    cVar.G0(ecdVar);
                    new p65(i, c.E(), cVar.A()).q(yhf.h(i).e(), bArr, z55Var, xjfVar);
                    cVar.f0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                    String str2 = bvbVar.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    xjfVar.a(str2);
                    break;
                }
                break;
            default:
                j3g j3gVar = (j3g) obj7;
                c cVar2 = (c) obj6;
                w8d w8dVar = (w8d) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                xjf xjfVar2 = (xjf) obj3;
                if (!c.b(j3gVar.f, cVar2.A())) {
                    xjfVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.u0(w8dVar, str3, 0L, str4, null, j3gVar.e, null, new x1g(j3gVar, xjfVar2, (byte) 2), null);
                    break;
                }
        }
    }
}
