// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class sr0 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new sr0());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        tr0 tr0Var = (tr0) view;
        w9c w9cVar = (w9c) fdcVar.H;
        tr0Var.a.setText(w9cVar.b);
        tr0Var.b.setText(w9cVar.c);
        if (tr0Var.c != z) {
            tr0Var.invalidate();
        }
        tr0Var.c = z;
        tr0Var.setWillNotDraw(!z);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new tr0(context);
    }
}
