// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g39 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new g39());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        fd6 fd6Var = (fd6) view;
        fd6Var.setGravity(gicVar.A);
        Object obj = gicVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = gicVar.H;
            ezb.X(fd6Var, intValue, obj2 instanceof yxb ? (yxb) obj2 : null);
        } else {
            dzb dzbVar = ezb.a;
            fd6Var.setTag(R.id.theme_bind, null);
            fd6Var.setTextColor((int) gicVar.C);
        }
        fd6Var.setTextSize(1, gicVar.B);
        fd6Var.setTypeface(gicVar.r ? bm.o() : null);
        int i = gicVar.i;
        fd6Var.setPadding(i, 0, i, gicVar.k);
        fd6Var.setText(gicVar.m);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new k31(context, null, (byte) 7);
    }
}
