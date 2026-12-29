// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nof implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ubf
    public final void a(Object obj) {
        f8f f8fVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((sof) ((zia) obj2).e).j(obj);
                break;
            case 1:
                nm.h3(new lkf((auf) obj2, (l2d) obj, r1));
                break;
            case 2:
                euf eufVar = (euf) obj2;
                r1 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (eufVar.a != r1) {
                    eufVar.a = r1;
                    eufVar.h0(eufVar.getParentActivity());
                    eufVar.l0();
                    eufVar.h.setText(eufVar.s != null ? fj6.V(null, null, 2131742500, Integer.valueOf(r1)) : fj6.V(null, null, 2131742498, Integer.valueOf(r1)));
                    break;
                }
                break;
            case 3:
                vyf vyfVar = (vyf) obj2;
                vyfVar.r = ((ArrayList) obj).size();
                xa xaVar = vyfVar.a;
                if (xaVar != null && (f8fVar = xaVar.j3) != null && xaVar.K) {
                    f8fVar.O(true);
                    break;
                }
                break;
            default:
                j4g j4gVar = (j4g) obj2;
                if (((p46) obj) == p46.d && ((b = j4gVar.s) == 2 || b == 3)) {
                    j4gVar.s = (byte) 1;
                }
                j4gVar.h.run();
                break;
        }
    }
}
