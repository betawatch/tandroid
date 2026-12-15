// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jla extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new jla());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        Object obj = iicVar.H;
        if (obj instanceof j19) {
            j19 j19Var = (j19) obj;
            ((lla) view).b(iicVar.m, j19Var.d, j19Var.e, z);
        } else if (obj instanceof yi7) {
            ((lla) view).a(iicVar.m, ((yi7) obj).b, true, z);
        }
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new lla(context);
    }
}
