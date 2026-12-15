// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xmc
    public final void a(Object obj) {
        rjc rjcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                r3d r3dVar = (r3d) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (r3dVar.a != b3) {
                    r3dVar.a = b3;
                    r3dVar.a0(r3dVar.getParentActivity());
                    r3dVar.e0();
                    r3dVar.h.setText(r3dVar.s != null ? hi6.V(null, null, 2131742645, Integer.valueOf(b3)) : hi6.V(null, null, 2131742643, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 1:
                j8d j8dVar = (j8d) obj2;
                j8dVar.r = ((ArrayList) obj).size();
                za zaVar = j8dVar.a;
                if (zaVar != null && (rjcVar = zaVar.h3) != null && zaVar.H) {
                    rjcVar.O(true);
                    break;
                }
                break;
            default:
                vdd vddVar = (vdd) obj2;
                if (((e46) obj) == e46.d && ((b = vddVar.s) == 2 || b == 3)) {
                    vddVar.s = (byte) 1;
                }
                vddVar.h.run();
                break;
        }
    }
}
