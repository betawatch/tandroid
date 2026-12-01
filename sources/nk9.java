// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class nk9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new nk9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ok9 ok9Var = (ok9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        fm9 fm9Var = (fm9) fdcVar.I;
        ok9Var.a = xk0Var;
        ok9Var.w = fm9Var;
        ok9Var.x = ve6.a0;
        ok9Var.c(xk0Var);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ok9(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
