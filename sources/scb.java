// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class scb extends edc {
    public static final /* synthetic */ int c = 0;
    public as2 b;

    static {
        edc.h(new scb());
    }

    @Override // edc
    public final void a(tb9 tb9Var, View view, fdc fdcVar) {
        ((ioa) view).l(fdcVar != null && fdcVar.h, false);
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ioa ioaVar = (ioa) view;
        ioaVar.k(fdcVar.w, (a87) fdcVar.H, false);
        ioaVar.i(fdcVar.e, false);
        ioaVar.l(fdcVar.h, false);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        if (this.b == null) {
            this.b = new as2(context, ysbVar);
        }
        ioa ioaVar = new ioa(context, this.b, i);
        ioaVar.x0 = true;
        ioaVar.e0 = true;
        return ioaVar;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.r == fdcVar2.r && fdcVar.e == fdcVar2.e && fdcVar.C == fdcVar2.C;
    }
}
