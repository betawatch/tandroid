// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o44 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new o44());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        p44 p44Var = (p44) view;
        p44Var.n = (shc) fdcVar.H;
        p44Var.r = fdcVar;
        p44Var.b(fdcVar.A, false);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new p44(context, ysbVar);
    }
}
