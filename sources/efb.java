// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                zfb zfbVar = sfbVar.N1;
                if (zfbVar != null) {
                    zfbVar.a(new HashSet(hashSet));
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
                zfb zfbVar2 = sfbVar3.N1;
                if (zfbVar2 != null) {
                    zfbVar2.a(new HashSet(hashSet2));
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
