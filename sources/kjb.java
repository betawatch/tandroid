// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class kjb implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sjb b;

    public /* synthetic */ kjb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                xjb xjbVar = sjbVar.d0;
                xjbVar.l1 = (g8c) obj;
                HashSet hashSet = xjbVar.t1;
                hashSet.clear();
                if (xjbVar.D1 && xjbVar.z1) {
                    xjbVar.z1 = false;
                }
                ubf ubfVar = xjbVar.P1;
                if (ubfVar != null) {
                    ubfVar.a(xjbVar.l1);
                }
                dkb dkbVar = xjbVar.Q1;
                if (dkbVar != null) {
                    dkbVar.a(new HashSet(hashSet));
                }
                sjbVar.h(true);
                break;
            case 1:
                xjb xjbVar2 = sjbVar.d0;
                int i = xjb.W1;
                xjbVar2.C0(new vjb(5, xjbVar2.a, (ArrayList) obj), new hg8(xjbVar2, b2), false);
                break;
            case 2:
                xjb xjbVar3 = sjbVar.d0;
                HashSet hashSet2 = xjbVar3.t1;
                hashSet2.add(Integer.valueOf(((qfb) obj).a));
                sjbVar.h(true);
                dkb dkbVar2 = xjbVar3.Q1;
                if (dkbVar2 != null) {
                    dkbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                sjbVar.M = str;
                sjbVar.h(false);
                break;
        }
    }
}
