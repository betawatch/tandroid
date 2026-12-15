// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u3d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cnc
    public final void a(Object obj) {
        vjc vjcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                v3d v3dVar = (v3d) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (v3dVar.a != b3) {
                    v3dVar.a = b3;
                    v3dVar.a0(v3dVar.getParentActivity());
                    v3dVar.e0();
                    v3dVar.h.setText(v3dVar.s != null ? ki6.V(null, null, 2131742645, Integer.valueOf(b3)) : ki6.V(null, null, 2131742643, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 1:
                o8d o8dVar = (o8d) obj2;
                o8dVar.r = ((ArrayList) obj).size();
                za zaVar = o8dVar.a;
                if (zaVar != null && (vjcVar = zaVar.h3) != null && zaVar.H) {
                    vjcVar.O(true);
                    break;
                }
                break;
            default:
                zdd zddVar = (zdd) obj2;
                if (((h46) obj) == h46.d && ((b = zddVar.s) == 2 || b == 3)) {
                    zddVar.s = (byte) 1;
                }
                zddVar.h.run();
                break;
        }
    }
}
