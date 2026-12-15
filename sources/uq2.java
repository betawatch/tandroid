// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uq2 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new uq2());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        long j = iicVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), iicVar.k, iicVar.m, iicVar.o, iicVar.r);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new vq2(aybVar, context, false);
    }
}
