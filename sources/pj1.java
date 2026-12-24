// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pj1 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new pj1());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        qj1 qj1Var = (qj1) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        qj1Var.setText(charSequence);
        qj1Var.r.setText(charSequence2);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new qj1(context, h8cVar);
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
