// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ggc extends yp {
    public final /* synthetic */ ogc c;

    public ggc(ogc ogcVar) {
        this.c = ogcVar;
    }

    @Override // yp
    public final int i(int i) {
        ogc ogcVar = this.c;
        lg9 adapter = ogcVar.n.getAdapter();
        ngc ngcVar = ogcVar.s;
        if (adapter == ngcVar) {
            if ((ngcVar.d.get(i) instanceof Integer) || i >= ngcVar.x) {
                return ngcVar.w;
            }
            return 1;
        }
        afb afbVar = ogcVar.w;
        SparseArray sparseArray = afbVar.s;
        if (i == afbVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return afbVar.e.a();
        }
        return 1;
    }
}
