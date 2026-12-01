// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rj9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new rj9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((sj9) view).i((xk0) fdcVar.H, (bn9) fdcVar.I);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        sj9 sj9Var = new sj9(i, ysbVar, context);
        sj9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return sj9Var;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
