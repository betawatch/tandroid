// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sja extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new sja());
    }

    public static fdc i(jr6 jr6Var, thc thcVar) {
        fdc L = fdc.L(sja.class);
        L.H = jr6Var;
        L.I = thcVar;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        tja tjaVar = (tja) view;
        Object obj = fdcVar.H;
        if (obj instanceof a87) {
            tjaVar.f((a87) obj, z);
        } else if (obj instanceof jr6) {
            jr6 jr6Var = (jr6) obj;
            tjaVar.setTag(jr6Var);
            tjaVar.f(jr6Var.e, z);
        }
        Object obj2 = fdcVar.I;
        if (obj2 instanceof thc) {
            tjaVar.setNeedPlayMessageListener((thc) obj2);
        }
        tjaVar.e(fdcVar.e, false);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d && fdcVar.H == fdcVar2.H;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        tja tjaVar = new tja(0, ysbVar, context);
        tjaVar.setCheckForButtonPress(true);
        return tjaVar;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d && fdcVar.H == fdcVar2.H;
    }
}
