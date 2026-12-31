// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qwf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yjf
    public final void a(Object obj) {
        kgf kgfVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((vwf) ((r7g) obj2).d).l(obj);
                break;
            case 1:
                pm.h3(new psf((y1g) obj2, (t8d) obj, r1));
                break;
            case 2:
                c2g c2gVar = (c2g) obj2;
                r1 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (c2gVar.a != r1) {
                    c2gVar.a = r1;
                    c2gVar.e0(c2gVar.getParentActivity());
                    c2gVar.k0();
                    c2gVar.h.setText(c2gVar.s != null ? rf6.V(null, null, 2131742498, Integer.valueOf(r1)) : rf6.V(null, null, 2131742496, Integer.valueOf(r1)));
                    break;
                }
                break;
            case 3:
                n6g n6gVar = (n6g) obj2;
                n6gVar.r = ((ArrayList) obj).size();
                za zaVar = n6gVar.a;
                if (zaVar != null && (kgfVar = zaVar.j3) != null && zaVar.K) {
                    kgfVar.O(true);
                    break;
                }
                break;
            default:
                ybg ybgVar = (ybg) obj2;
                if (((e16) obj) == e16.d && ((b = ybgVar.s) == 2 || b == 3)) {
                    ybgVar.s = (byte) 1;
                }
                ybgVar.h.run();
                break;
        }
    }
}
