// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q84 extends edc {
    static {
        edc.h(new q84());
    }

    public static fdc i(String str, CharSequence charSequence, int i) {
        fdc L = fdc.L(q84.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((r84) view).a(fdcVar.A, fdcVar.m, fdcVar.n);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new r84(0, ysbVar, context);
    }
}
