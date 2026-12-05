// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t09 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new t09());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ya6 ya6Var = (ya6) view;
        ya6Var.setGravity(rfcVar.A);
        Object obj = rfcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = rfcVar.H;
            jwb.X(ya6Var, intValue, obj2 instanceof hvb ? (hvb) obj2 : null);
        } else {
            iwb iwbVar = jwb.a;
            ya6Var.setTag(R.id.theme_bind, null);
            ya6Var.setTextColor((int) rfcVar.C);
        }
        ya6Var.setTextSize(1, rfcVar.B);
        ya6Var.setTypeface(rfcVar.r ? pl.o() : null);
        int i = rfcVar.i;
        ya6Var.setPadding(i, 0, i, rfcVar.k);
        ya6Var.setText(rfcVar.m);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new a31(context, null, (byte) 7);
    }
}
