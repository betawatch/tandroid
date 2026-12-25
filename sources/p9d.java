// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p9d implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p9d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cxc
    public final void a(Object obj) {
        jtc jtcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((u9d) ((qqa) obj2).e).m(obj);
                break;
            case 1:
                cn.g3(new l9d((dfd) obj2, (TLRPC.UserFull) obj, (byte) 18));
                break;
            case 2:
                hfd hfdVar = (hfd) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (hfdVar.a != b3) {
                    hfdVar.a = b3;
                    hfdVar.g0(hfdVar.getParentActivity());
                    hfdVar.k0();
                    hfdVar.h.setText(hfdVar.s != null ? uo6.V(null, null, 2131742535, Integer.valueOf(b3)) : uo6.V(null, null, 2131742533, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 3:
                akd akdVar = (akd) obj2;
                akdVar.r = ((ArrayList) obj).size();
                za zaVar = akdVar.a;
                if (zaVar != null && (jtcVar = zaVar.j3) != null && zaVar.K) {
                    jtcVar.O(true);
                    break;
                }
                break;
            default:
                qpd qpdVar = (qpd) obj2;
                if (((qa6) obj) == qa6.d && ((b = qpdVar.s) == 2 || b == 3)) {
                    qpdVar.s = (byte) 1;
                }
                qpdVar.h.run();
                break;
        }
    }
}
