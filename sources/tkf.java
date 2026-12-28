// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tkf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tkf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d8f
    public final void a(Object obj) {
        o4f o4fVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((ykf) ((fha) obj2).e).j(obj);
                break;
            case 1:
                nm.h3(new qkf((hqf) obj2, (rzc) obj, (byte) 17));
                break;
            case 2:
                lqf lqfVar = (lqf) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (lqfVar.a != b3) {
                    lqfVar.a = b3;
                    lqfVar.h0(lqfVar.getParentActivity());
                    lqfVar.l0();
                    lqfVar.h.setText(lqfVar.s != null ? ki6.V(null, null, 2131742535, Integer.valueOf(b3)) : ki6.V(null, null, 2131742533, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 3:
                yuf yufVar = (yuf) obj2;
                yufVar.r = ((ArrayList) obj).size();
                xa xaVar = yufVar.a;
                if (xaVar != null && (o4fVar = xaVar.j3) != null && xaVar.K) {
                    o4fVar.O(true);
                    break;
                }
                break;
            default:
                o0g o0gVar = (o0g) obj2;
                if (((o46) obj) == o46.d && ((b = o0gVar.s) == 2 || b == 3)) {
                    o0gVar.s = (byte) 1;
                }
                o0gVar.h.run();
                break;
        }
    }
}
