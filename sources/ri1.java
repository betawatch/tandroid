// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ri1 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ri1());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        si1 si1Var = (si1) view;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        si1Var.setText(charSequence);
        si1Var.r.setText(charSequence2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new si1(context, f6cVar);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
