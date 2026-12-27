// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lb9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new lb9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        pj6 pj6Var = (pj6) view;
        pj6Var.setGravity(lceVar.A);
        Object obj = lceVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = lceVar.H;
            qsd.X(pj6Var, intValue, obj2 instanceof krd ? (krd) obj2 : null);
        } else {
            psd psdVar = qsd.a;
            pj6Var.setTag(R.id.theme_bind, null);
            pj6Var.setTextColor((int) lceVar.C);
        }
        pj6Var.setTextSize(1, lceVar.B);
        pj6Var.setTypeface(lceVar.r ? an.o() : null);
        int i = lceVar.i;
        pj6Var.setPadding(i, 0, i, lceVar.k);
        pj6Var.setText(lceVar.m);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new w41(context, null, (byte) 7);
    }
}
