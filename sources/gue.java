// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gue implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gue(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qhe
    public final void a(Object obj) {
        wde wdeVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((lue) ((t5f) obj2).e).n(obj);
                break;
            case 1:
                an.h3(new lse((uze) obj2, (TLRPC.UserFull) obj, (byte) 20));
                break;
            case 2:
                yze yzeVar = (yze) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (yzeVar.a != b3) {
                    yzeVar.a = b3;
                    yzeVar.h0(yzeVar.getParentActivity());
                    yzeVar.l0();
                    yzeVar.h.setText(yzeVar.s != null ? qo6.V(null, null, 2131742535, Integer.valueOf(b3)) : qo6.V(null, null, 2131742533, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 3:
                q4f q4fVar = (q4f) obj2;
                q4fVar.r = ((ArrayList) obj).size();
                za zaVar = q4fVar.a;
                if (zaVar != null && (wdeVar = zaVar.j3) != null && zaVar.K) {
                    wdeVar.O(true);
                    break;
                }
                break;
            default:
                eaf eafVar = (eaf) obj2;
                if (((la6) obj) == la6.d && ((b = eafVar.s) == 2 || b == 3)) {
                    eafVar.s = (byte) 1;
                }
                eafVar.h.run();
                break;
        }
    }
}
