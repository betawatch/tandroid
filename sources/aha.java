// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class aha extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new aha());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        Object obj = hdcVar.H;
        if (obj instanceof xw8) {
            xw8 xw8Var = (xw8) obj;
            ((cha) view).b(hdcVar.m, xw8Var.d, xw8Var.e, z);
        } else if (obj instanceof sf7) {
            ((cha) view).a(hdcVar.m, ((sf7) obj).b, true, z);
        }
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new cha(context);
    }
}
