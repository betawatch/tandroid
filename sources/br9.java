// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class br9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new br9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((dr9) view).d((xk0) fdcVar.H, (ar9) fdcVar.I, fdcVar.s);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        dr9 dr9Var = new dr9(context, ysbVar);
        dr9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return dr9Var;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
