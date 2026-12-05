// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e32 extends qfc {
    static {
        qfc.h(new e32());
    }

    public static rfc i(CharSequence charSequence, String str) {
        rfc L = rfc.L(e32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new f32(context, hvbVar);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
