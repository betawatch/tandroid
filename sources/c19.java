// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c19 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new c19());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        db6 db6Var = (db6) view;
        db6Var.setGravity(yfcVar.A);
        Object obj = yfcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = yfcVar.H;
            qwb.X(db6Var, intValue, obj2 instanceof nvb ? (nvb) obj2 : null);
        } else {
            pwb pwbVar = qwb.a;
            db6Var.setTag(R.id.theme_bind, null);
            db6Var.setTextColor((int) yfcVar.C);
        }
        db6Var.setTextSize(1, yfcVar.B);
        db6Var.setTypeface(yfcVar.r ? ul.o() : null);
        int i = yfcVar.i;
        db6Var.setPadding(i, 0, i, yfcVar.k);
        db6Var.setText(yfcVar.m);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new f31(context, null, (byte) 7);
    }
}
