// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sse implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sse(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ege
    public final void a(Object obj) {
        kce kceVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((xse) ((e4f) obj2).e).n(obj);
                break;
            case 1:
                an.h3(new pse((gye) obj2, (TLRPC.UserFull) obj, (byte) 17));
                break;
            case 2:
                kye kyeVar = (kye) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (kyeVar.a != b3) {
                    kyeVar.a = b3;
                    kyeVar.h0(kyeVar.getParentActivity());
                    kyeVar.l0();
                    kyeVar.h.setText(kyeVar.s != null ? oo6.V(null, null, 2131742535, Integer.valueOf(b3)) : oo6.V(null, null, 2131742533, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 3:
                a3f a3fVar = (a3f) obj2;
                a3fVar.r = ((ArrayList) obj).size();
                za zaVar = a3fVar.a;
                if (zaVar != null && (kceVar = zaVar.j3) != null && zaVar.K) {
                    kceVar.O(true);
                    break;
                }
                break;
            default:
                p8f p8fVar = (p8f) obj2;
                if (((ja6) obj) == ja6.d && ((b = p8fVar.s) == 2 || b == 3)) {
                    p8fVar.s = (byte) 1;
                }
                p8fVar.h.run();
                break;
        }
    }
}
