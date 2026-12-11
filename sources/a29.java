// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a29 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new a29());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        hc6 hc6Var = (hc6) view;
        hc6Var.setGravity(ggcVar.A);
        Object obj = ggcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = ggcVar.H;
            hxb.X(hc6Var, intValue, obj2 instanceof ewb ? (ewb) obj2 : null);
        } else {
            gxb gxbVar = hxb.a;
            hc6Var.setTag(R.id.theme_bind, null);
            hc6Var.setTextColor((int) ggcVar.C);
        }
        hc6Var.setTextSize(1, ggcVar.B);
        hc6Var.setTypeface(ggcVar.r ? am.o() : null);
        int i = ggcVar.i;
        hc6Var.setPadding(i, 0, i, ggcVar.k);
        hc6Var.setText(ggcVar.m);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new k31(context, null, (byte) 7);
    }
}
