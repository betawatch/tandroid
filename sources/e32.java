// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e32 extends bec {
    static {
        bec.h(new e32());
    }

    public static cec i(CharSequence charSequence, String str) {
        cec L = cec.L(e32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new f32(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
