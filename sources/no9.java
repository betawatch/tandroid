// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class no9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new no9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((oo9) view).c = (wl0) iicVar.H;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new oo9(context, aybVar);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
