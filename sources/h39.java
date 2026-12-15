// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h39 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new h39());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        gd6 gd6Var = (gd6) view;
        gd6Var.setGravity(iicVar.A);
        Object obj = iicVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = iicVar.H;
            gzb.X(gd6Var, intValue, obj2 instanceof ayb ? (ayb) obj2 : null);
        } else {
            fzb fzbVar = gzb.a;
            gd6Var.setTag(R.id.theme_bind, null);
            gd6Var.setTextColor((int) iicVar.C);
        }
        gd6Var.setTextSize(1, iicVar.B);
        gd6Var.setTypeface(iicVar.r ? bm.o() : null);
        int i = iicVar.i;
        gd6Var.setPadding(i, 0, i, iicVar.k);
        gd6Var.setText(iicVar.m);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new k31(context, null, (byte) 7);
    }
}
