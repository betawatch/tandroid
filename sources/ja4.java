// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ja4 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new ja4());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ka4 ka4Var = (ka4) view;
        ka4Var.a((TLRPC.StickerSetCovered) fdcVar.H, z, fdcVar.u, false);
        ka4Var.f.a(fdcVar.u, false);
        ka4Var.setAddOnClickListener(fdcVar.E);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ka4(context, ysbVar);
    }
}
