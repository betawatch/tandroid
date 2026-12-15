// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pjb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ pjb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                dkb dkbVar = xjbVar.a0;
                dkbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = dkbVar.q1;
                hashSet.clear();
                if (dkbVar.A1 && dkbVar.w1) {
                    dkbVar.w1 = false;
                }
                cnc cncVar = dkbVar.M1;
                if (cncVar != null) {
                    cncVar.a(dkbVar.i1);
                }
                jkb jkbVar = dkbVar.N1;
                if (jkbVar != null) {
                    jkbVar.a(new HashSet(hashSet));
                }
                xjbVar.h(true);
                break;
            case 1:
                dkb dkbVar2 = xjbVar.a0;
                int i = dkb.T1;
                dkbVar2.B0(new bkb(5, dkbVar2.a, (ArrayList) obj), new ve8(dkbVar2, b2), false);
                break;
            case 2:
                dkb dkbVar3 = xjbVar.a0;
                HashSet hashSet2 = dkbVar3.q1;
                hashSet2.add(Integer.valueOf(((yfb) obj).a));
                xjbVar.h(true);
                jkb jkbVar2 = dkbVar3.N1;
                if (jkbVar2 != null) {
                    jkbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                xjbVar.J = str;
                xjbVar.h(false);
                break;
        }
    }
}
