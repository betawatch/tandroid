// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ba9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ba9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        mi6 mi6Var = (mi6) view;
        mi6Var.setGravity(zqcVar.A);
        Object obj = zqcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = zqcVar.H;
            m7c.X(mi6Var, intValue, obj2 instanceof f6c ? (f6c) obj2 : null);
        } else {
            l7c l7cVar = m7c.a;
            mi6Var.setTag(R.id.theme_bind, null);
            mi6Var.setTextColor((int) zqcVar.C);
        }
        mi6Var.setTextSize(1, zqcVar.B);
        mi6Var.setTypeface(zqcVar.r ? cm.o() : null);
        int i = zqcVar.i;
        mi6Var.setPadding(i, 0, i, zqcVar.k);
        mi6Var.setText(zqcVar.m);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new c41(context, null, (byte) 7);
    }
}
