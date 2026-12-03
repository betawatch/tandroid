// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f32 extends bec {
    static {
        bec.h(new f32());
    }

    public static cec i(CharSequence charSequence, String str) {
        cec L = cec.L(f32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        g32 g32Var = (g32) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        g32Var.b.setText(charSequence);
        g32Var.c.setText(charSequence2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new g32(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
