// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class djb implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ljb b;

    public /* synthetic */ djb(ljb ljbVar, byte b) {
        this.a = b;
        this.b = ljbVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ljb ljbVar = this.b;
        switch (b) {
            case 0:
                rjb rjbVar = ljbVar.a0;
                rjbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = rjbVar.q1;
                hashSet.clear();
                if (rjbVar.A1 && rjbVar.w1) {
                    rjbVar.w1 = false;
                }
                qmc qmcVar = rjbVar.M1;
                if (qmcVar != null) {
                    qmcVar.a(rjbVar.i1);
                }
                xjb xjbVar = rjbVar.N1;
                if (xjbVar != null) {
                    xjbVar.a(new HashSet(hashSet));
                }
                ljbVar.h(true);
                break;
            case 1:
                rjb rjbVar2 = ljbVar.a0;
                int i = rjb.T1;
                rjbVar2.B0(new pjb(5, rjbVar2.a, (ArrayList) obj), new pe8(rjbVar2, b2), false);
                break;
            case 2:
                rjb rjbVar3 = ljbVar.a0;
                HashSet hashSet2 = rjbVar3.q1;
                hashSet2.add(Integer.valueOf(((sfb) obj).a));
                ljbVar.h(true);
                xjb xjbVar2 = rjbVar3.N1;
                if (xjbVar2 != null) {
                    xjbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ljbVar.J = str;
                ljbVar.h(false);
                break;
        }
    }
}
