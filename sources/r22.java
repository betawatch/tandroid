// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class r22 extends gdc {
    static {
        gdc.h(new r22());
    }

    public static hdc i(CharSequence charSequence, String str) {
        hdc L = hdc.L(r22.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        s22 s22Var = (s22) view;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        s22Var.b.setText(charSequence);
        s22Var.c.setText(charSequence2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new s22(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
