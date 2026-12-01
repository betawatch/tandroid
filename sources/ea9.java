// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ea9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new ea9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        j97 j97Var = (j97) view;
        j97Var.a((TLObject) fdcVar.H, fdcVar.A, true);
        j97Var.setOnClickListener(fdcVar.E);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.C == fdcVar2.C;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        j97 j97Var = new j97(context);
        j97Var.setBackground(ctb.L0(false));
        return j97Var;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.C == fdcVar2.C;
    }
}
