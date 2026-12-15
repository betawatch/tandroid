// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class njb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vjb b;

    public /* synthetic */ njb(vjb vjbVar, byte b) {
        this.a = b;
        this.b = vjbVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        vjb vjbVar = this.b;
        switch (b) {
            case 0:
                bkb bkbVar = vjbVar.a0;
                bkbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = bkbVar.q1;
                hashSet.clear();
                if (bkbVar.A1 && bkbVar.w1) {
                    bkbVar.w1 = false;
                }
                zmc zmcVar = bkbVar.M1;
                if (zmcVar != null) {
                    zmcVar.a(bkbVar.i1);
                }
                hkb hkbVar = bkbVar.N1;
                if (hkbVar != null) {
                    hkbVar.a(new HashSet(hashSet));
                }
                vjbVar.h(true);
                break;
            case 1:
                bkb bkbVar2 = vjbVar.a0;
                int i = bkb.T1;
                bkbVar2.B0(new zjb(5, bkbVar2.a, (ArrayList) obj), new te8(bkbVar2, b2), false);
                break;
            case 2:
                bkb bkbVar3 = vjbVar.a0;
                HashSet hashSet2 = bkbVar3.q1;
                hashSet2.add(Integer.valueOf(((wfb) obj).a));
                vjbVar.h(true);
                hkb hkbVar2 = bkbVar3.N1;
                if (hkbVar2 != null) {
                    hkbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                vjbVar.J = str;
                vjbVar.h(false);
                break;
        }
    }
}
