// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ty8 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new ty8());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        t96 t96Var = (t96) view;
        t96Var.setGravity(fdcVar.A);
        Object obj = fdcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = fdcVar.H;
            aub.X(t96Var, intValue, obj2 instanceof ysb ? (ysb) obj2 : null);
        } else {
            ztb ztbVar = aub.a;
            t96Var.setTag(R.id.theme_bind, null);
            t96Var.setTextColor((int) fdcVar.C);
        }
        t96Var.setTextSize(1, fdcVar.B);
        t96Var.setTypeface(fdcVar.r ? gl.o() : null);
        int i = fdcVar.i;
        t96Var.setPadding(i, 0, i, fdcVar.k);
        t96Var.setText(fdcVar.m);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new n21(context, null, (byte) 7);
    }
}
