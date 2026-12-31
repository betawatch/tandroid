// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class fcb implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncb b;

    public /* synthetic */ fcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                tcb tcbVar = ncbVar.d0;
                tcbVar.l1 = (h4c) obj;
                HashSet hashSet = tcbVar.t1;
                hashSet.clear();
                if (tcbVar.D1 && tcbVar.z1) {
                    tcbVar.z1 = false;
                }
                yjf yjfVar = tcbVar.P1;
                if (yjfVar != null) {
                    yjfVar.a(tcbVar.l1);
                }
                ycb ycbVar = tcbVar.Q1;
                if (ycbVar != null) {
                    ycbVar.a(new HashSet(hashSet));
                }
                ncbVar.h(true);
                break;
            case 1:
                tcb tcbVar2 = ncbVar.d0;
                int i = tcb.W1;
                tcbVar2.B0(new rcb(5, tcbVar2.a, (ArrayList) obj), new lb8(tcbVar2, b2), false);
                break;
            case 2:
                tcb tcbVar3 = ncbVar.d0;
                HashSet hashSet2 = tcbVar3.t1;
                hashSet2.add(Integer.valueOf(((m8b) obj).a));
                ncbVar.h(true);
                ycb ycbVar2 = tcbVar3.Q1;
                if (ycbVar2 != null) {
                    ycbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ncbVar.M = str;
                ncbVar.h(false);
                break;
        }
    }
}
