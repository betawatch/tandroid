// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r22 extends edc {
    static {
        edc.h(new r22());
    }

    public static fdc i(CharSequence charSequence, String str) {
        fdc L = fdc.L(r22.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        s22 s22Var = (s22) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        s22Var.b.setText(charSequence);
        s22Var.c.setText(charSequence2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new s22(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
