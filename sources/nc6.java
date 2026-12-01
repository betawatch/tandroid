// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class nc6 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new nc6());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((oc6) view).set((tc6) fdcVar.H);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        oc6 oc6Var = new oc6(i, context, false);
        oc6Var.setLayoutParams(new kc9(-2, -2));
        return oc6Var;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.H == fdcVar2.H;
    }
}
