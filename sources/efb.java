// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class efb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nfb b;

    public /* synthetic */ efb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                sfb sfbVar = nfbVar.a0;
                sfbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = sfbVar.q1;
                hashSet.clear();
                if (sfbVar.A1 && sfbVar.w1) {
                    sfbVar.w1 = false;
                }
                qic qicVar = sfbVar.M1;
                if (qicVar != null) {
                    qicVar.a(sfbVar.i1);
                }
                yfb yfbVar = sfbVar.N1;
                if (yfbVar != null) {
                    yfbVar.a(new HashSet(hashSet));
                }
                nfbVar.h(true);
                break;
            case 1:
                sfb sfbVar2 = nfbVar.a0;
                int i = sfb.T1;
                sfbVar2.B0(new qfb(5, sfbVar2.a, (ArrayList) obj), new ab8(sfbVar2, b2), false);
                break;
            case 2:
                sfb sfbVar3 = nfbVar.a0;
                HashSet hashSet2 = sfbVar3.q1;
                hashSet2.add(Integer.valueOf(((rbb) obj).a));
                nfbVar.h(true);
                yfb yfbVar2 = sfbVar3.N1;
                if (yfbVar2 != null) {
                    yfbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                nfbVar.J = str;
                nfbVar.h(false);
                break;
        }
    }
}
