// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pb9 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new pb9());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        vj6 vj6Var = (vj6) view;
        vj6Var.setGravity(htcVar.A);
        Object obj = htcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = htcVar.H;
            n9c.X(vj6Var, intValue, obj2 instanceof h8c ? (h8c) obj2 : null);
        } else {
            m9c m9cVar = n9c.a;
            vj6Var.setTag(R.id.theme_bind, null);
            vj6Var.setTextColor((int) htcVar.C);
        }
        vj6Var.setTextSize(1, htcVar.B);
        vj6Var.setTypeface(htcVar.r ? cn.o() : null);
        int i = htcVar.i;
        vj6Var.setPadding(i, 0, i, htcVar.k);
        vj6Var.setText(htcVar.m);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new c51(context, null, (byte) 7);
    }
}
