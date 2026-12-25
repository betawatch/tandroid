// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ksb implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ssb b;

    public /* synthetic */ ksb(ssb ssbVar, byte b) {
        this.a = b;
        this.b = ssbVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ssb ssbVar = this.b;
        switch (b) {
            case 0:
                ysb ysbVar = ssbVar.d0;
                ysbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = ysbVar.t1;
                hashSet.clear();
                if (ysbVar.D1 && ysbVar.z1) {
                    ysbVar.z1 = false;
                }
                cxc cxcVar = ysbVar.P1;
                if (cxcVar != null) {
                    cxcVar.a(ysbVar.l1);
                }
                ftb ftbVar = ysbVar.Q1;
                if (ftbVar != null) {
                    ftbVar.a(new HashSet(hashSet));
                }
                ssbVar.h(true);
                break;
            case 1:
                ysb ysbVar2 = ssbVar.d0;
                int i = ysb.W1;
                ysbVar2.C0(new wsb(5, ysbVar2.a, (ArrayList) obj), new xl8(ysbVar2, b2), false);
                break;
            case 2:
                ysb ysbVar3 = ssbVar.d0;
                HashSet hashSet2 = ysbVar3.t1;
                hashSet2.add(Integer.valueOf(((oob) obj).a));
                ssbVar.h(true);
                ftb ftbVar2 = ysbVar3.Q1;
                if (ftbVar2 != null) {
                    ftbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ssbVar.M = str;
                ssbVar.h(false);
                break;
        }
    }
}
