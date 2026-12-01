// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class leb implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ueb b;

    public /* synthetic */ leb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                zeb zebVar = uebVar.a0;
                zebVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = zebVar.q1;
                hashSet.clear();
                if (zebVar.A1 && zebVar.w1) {
                    zebVar.w1 = false;
                }
                vhc vhcVar = zebVar.M1;
                if (vhcVar != null) {
                    vhcVar.a(zebVar.i1);
                }
                gfb gfbVar = zebVar.N1;
                if (gfbVar != null) {
                    gfbVar.a(new HashSet(hashSet));
                }
                uebVar.h(true);
                break;
            case 1:
                zeb zebVar2 = uebVar.a0;
                int i = zeb.T1;
                zebVar2.B0(new xeb(5, zebVar2.a, (ArrayList) obj), new ka8(zebVar2, b2), false);
                break;
            case 2:
                zeb zebVar3 = uebVar.a0;
                HashSet hashSet2 = zebVar3.q1;
                hashSet2.add(Integer.valueOf(((yab) obj).a));
                uebVar.h(true);
                gfb gfbVar2 = zebVar3.N1;
                if (gfbVar2 != null) {
                    gfbVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                uebVar.J = str;
                uebVar.h(false);
                break;
        }
    }
}
