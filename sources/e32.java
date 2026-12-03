// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e32 extends aec {
    static {
        aec.h(new e32());
    }

    public static bec i(CharSequence charSequence, String str) {
        bec L = bec.L(e32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new f32(context, rtbVar);
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
