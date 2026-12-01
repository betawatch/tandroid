// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kga extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new kga());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((lga) view).set(fdcVar.A);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.A == fdcVar2.A;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new lga(context, ysbVar);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }
}
