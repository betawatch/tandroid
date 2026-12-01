// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class tm2 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new tm2());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        view.requestLayout();
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        um2 um2Var = new um2(context, ysbVar, (byte) 0);
        um2Var.setIsSingleCell(true);
        um2Var.setViewType(35);
        return um2Var;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
