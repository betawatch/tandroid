// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uz2 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new uz2());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        q7a q7aVar = (q7a) view;
        q7aVar.w = (TLRPC.TL_help_country) fdcVar.H;
        q7aVar.f();
        q7aVar.setDivider(z);
        q7aVar.c(fdcVar.e, false);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.J(fdcVar2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        q7a q7aVar = new q7a(context, ysbVar);
        q7aVar.setBackground(null);
        return q7aVar;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.K(fdcVar2);
    }
}
