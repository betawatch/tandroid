// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3d implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zmc
    public final void a(Object obj) {
        tjc tjcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                t3d t3dVar = (t3d) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (t3dVar.a != b3) {
                    t3dVar.a = b3;
                    t3dVar.a0(t3dVar.getParentActivity());
                    t3dVar.e0();
                    t3dVar.h.setText(t3dVar.s != null ? ii6.V(null, null, 2131742645, Integer.valueOf(b3)) : ii6.V(null, null, 2131742643, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 1:
                m8d m8dVar = (m8d) obj2;
                m8dVar.r = ((ArrayList) obj).size();
                za zaVar = m8dVar.a;
                if (zaVar != null && (tjcVar = zaVar.h3) != null && zaVar.H) {
                    tjcVar.O(true);
                    break;
                }
                break;
            default:
                xdd xddVar = (xdd) obj2;
                if (((f46) obj) == f46.d && ((b = xddVar.s) == 2 || b == 3)) {
                    xddVar.s = (byte) 1;
                }
                xddVar.h.run();
                break;
        }
    }
}
