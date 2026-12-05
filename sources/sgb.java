// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sgb implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ahb b;

    public /* synthetic */ sgb(ahb ahbVar, byte b) {
        this.a = b;
        this.b = ahbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ahb ahbVar = this.b;
        switch (b) {
            case 0:
                fhb fhbVar = ahbVar.a0;
                fhbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = fhbVar.q1;
                hashSet.clear();
                if (fhbVar.A1 && fhbVar.w1) {
                    fhbVar.w1 = false;
                }
                fkc fkcVar = fhbVar.M1;
                if (fkcVar != null) {
                    fkcVar.a(fhbVar.i1);
                }
                lhb lhbVar = fhbVar.N1;
                if (lhbVar != null) {
                    lhbVar.a(new HashSet(hashSet));
                }
                ahbVar.h(true);
                break;
            case 1:
                fhb fhbVar2 = ahbVar.a0;
                int i = fhb.T1;
                fhbVar2.B0(new dhb(5, fhbVar2.a, (ArrayList) obj), new kc8(fhbVar2, b2), false);
                break;
            case 2:
                fhb fhbVar3 = ahbVar.a0;
                HashSet hashSet2 = fhbVar3.q1;
                hashSet2.add(Integer.valueOf(((gdb) obj).a));
                ahbVar.h(true);
                lhb lhbVar2 = fhbVar3.N1;
                if (lhbVar2 != null) {
                    lhbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ahbVar.J = str;
                ahbVar.h(false);
                break;
        }
    }
}
