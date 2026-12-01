// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ph9 extends edc {
    static {
        edc.h(new ph9());
    }

    public static fdc i(String str) {
        fdc L = fdc.L(ph9.class);
        L.m = str;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((qh9) view).set(fdcVar.m);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new qh9(context, ysbVar);
    }
}
