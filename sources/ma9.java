// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ma9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ma9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        nj6 nj6Var = (nj6) view;
        nj6Var.setGravity(zaeVar.A);
        Object obj = zaeVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = zaeVar.H;
            hrd.X(nj6Var, intValue, obj2 instanceof bqd ? (bqd) obj2 : null);
        } else {
            grd grdVar = hrd.a;
            nj6Var.setTag(R.id.theme_bind, null);
            nj6Var.setTextColor((int) zaeVar.C);
        }
        nj6Var.setTextSize(1, zaeVar.B);
        nj6Var.setTypeface(zaeVar.r ? an.o() : null);
        int i = zaeVar.i;
        nj6Var.setPadding(i, 0, i, zaeVar.k);
        nj6Var.setText(zaeVar.m);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new v41(context, null, (byte) 7);
    }
}
