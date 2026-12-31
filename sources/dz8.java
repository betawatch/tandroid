// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dz8 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new dz8());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        aa6 aa6Var = (aa6) view;
        aa6Var.setGravity(affVar.A);
        Object obj = affVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = affVar.H;
            bwe.X(aa6Var, intValue, obj2 instanceof wue ? (wue) obj2 : null);
        } else {
            awe aweVar = bwe.a;
            aa6Var.setTag(R.id.theme_bind, null);
            aa6Var.setTextColor((int) affVar.C);
        }
        aa6Var.setTextSize(1, affVar.B);
        aa6Var.setTypeface(affVar.r ? pm.o() : null);
        int i = affVar.i;
        aa6Var.setPadding(i, 0, i, affVar.k);
        aa6Var.setText(affVar.m);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new kk(context, null, (byte) 9);
    }
}
