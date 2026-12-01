// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class sr0 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new sr0());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        tr0 tr0Var = (tr0) view;
        z9c z9cVar = (z9c) hdcVar.H;
        tr0Var.a.setText(z9cVar.b);
        tr0Var.b.setText(z9cVar.c);
        if (tr0Var.c != z) {
            tr0Var.invalidate();
        }
        tr0Var.c = z;
        tr0Var.setWillNotDraw(!z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new tr0(context);
    }
}
