// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ib4 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new ib4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        nb4 nb4Var = (nb4) view;
        nb4Var.Q = z;
        nb4Var.setHost(tecVar instanceof kb4 ? (kb4) tecVar : null);
        if (nb4Var.h0 != 0.0f) {
            nb4Var.h0 = 0.0f;
            nb4Var.invalidate();
        }
        nb4Var.setScrimHidden(false);
        nb4Var.o((a87) fdcVar.H, (ArrayList) fdcVar.I);
        nb4Var.invalidate();
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.H == fdcVar2.H && Objects.equals(fdcVar.I, fdcVar2.I) && fdcVar.j == fdcVar2.j;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new nb4(i, ysbVar, context);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d && fdcVar.C == fdcVar2.C;
    }
}
