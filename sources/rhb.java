// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rhb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zhb b;

    public /* synthetic */ rhb(zhb zhbVar, byte b) {
        this.a = b;
        this.b = zhbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        zhb zhbVar = this.b;
        switch (b) {
            case 0:
                eib eibVar = zhbVar.a0;
                eibVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = eibVar.q1;
                hashSet.clear();
                if (eibVar.A1 && eibVar.w1) {
                    eibVar.w1 = false;
                }
                xkc xkcVar = eibVar.M1;
                if (xkcVar != null) {
                    xkcVar.a(eibVar.i1);
                }
                kib kibVar = eibVar.N1;
                if (kibVar != null) {
                    kibVar.a(new HashSet(hashSet));
                }
                zhbVar.h(true);
                break;
            case 1:
                eib eibVar2 = zhbVar.a0;
                int i = eib.T1;
                eibVar2.B0(new cib(5, eibVar2.a, (ArrayList) obj), new nd8(eibVar2, b2), false);
                break;
            case 2:
                eib eibVar3 = zhbVar.a0;
                HashSet hashSet2 = eibVar3.q1;
                hashSet2.add(Integer.valueOf(((geb) obj).a));
                zhbVar.h(true);
                kib kibVar2 = eibVar3.N1;
                if (kibVar2 != null) {
                    kibVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                zhbVar.J = str;
                zhbVar.h(false);
                break;
        }
    }
}
