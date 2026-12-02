// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class uy8 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new uy8());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        t96 t96Var = (t96) view;
        t96Var.setGravity(hdcVar.A);
        Object obj = hdcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = hdcVar.H;
            cub.X(t96Var, intValue, obj2 instanceof atb ? (atb) obj2 : null);
        } else {
            bub bubVar = cub.a;
            t96Var.setTag(R.id.theme_bind, null);
            t96Var.setTextColor((int) hdcVar.C);
        }
        t96Var.setTextSize(1, hdcVar.B);
        t96Var.setTypeface(hdcVar.r ? gl.o() : null);
        int i = hdcVar.i;
        t96Var.setPadding(i, 0, i, hdcVar.k);
        t96Var.setText(hdcVar.m);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new n21(context, null, (byte) 7);
    }
}
