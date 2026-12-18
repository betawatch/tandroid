// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pdd implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pdd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yvc
    public final void a(Object obj) {
        ksc kscVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                cm.f3(new mad((zdd) obj2, (TLRPC.UserFull) obj, (byte) 9));
                break;
            case 1:
                ced cedVar = (ced) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (cedVar.a != b3) {
                    cedVar.a = b3;
                    cedVar.g0(cedVar.getParentActivity());
                    cedVar.k0();
                    cedVar.h.setText(cedVar.s != null ? on6.V(null, null, 2131742608, Integer.valueOf(b3)) : on6.V(null, null, 2131742606, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 2:
                uid uidVar = (uid) obj2;
                uidVar.r = ((ArrayList) obj).size();
                za zaVar = uidVar.a;
                if (zaVar != null && (kscVar = zaVar.k3) != null && zaVar.K) {
                    kscVar.O(true);
                    break;
                }
                break;
            default:
                kod kodVar = (kod) obj2;
                if (((l96) obj) == l96.d && ((b = kodVar.s) == 2 || b == 3)) {
                    kodVar.s = (byte) 1;
                }
                kodVar.h.run();
                break;
        }
    }
}
