// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hw8 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new hw8());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        s76 s76Var = (s76) view;
        s76Var.setGravity(tacVar.A);
        Object obj = tacVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = tacVar.H;
            nrb.X(s76Var, intValue, obj2 instanceof kqb ? (kqb) obj2 : null);
        } else {
            mrb mrbVar = nrb.a;
            s76Var.setTag(R.id.theme_bind, null);
            s76Var.setTextColor((int) tacVar.C);
        }
        s76Var.setTextSize(1, tacVar.B);
        s76Var.setTypeface(tacVar.r ? gl.o() : null);
        int i = tacVar.i;
        s76Var.setPadding(i, 0, i, tacVar.k);
        s76Var.setText(tacVar.m);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new c21(context, null, (byte) 7);
    }
}
