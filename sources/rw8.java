// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rw8 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new rw8());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        n86 n86Var = (n86) view;
        n86Var.setGravity(ebcVar.A);
        Object obj = ebcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = ebcVar.H;
            asb.X(n86Var, intValue, obj2 instanceof wqb ? (wqb) obj2 : null);
        } else {
            zrb zrbVar = asb.a;
            n86Var.setTag(R.id.theme_bind, null);
            n86Var.setTextColor((int) ebcVar.C);
        }
        n86Var.setTextSize(1, ebcVar.B);
        n86Var.setTypeface(ebcVar.r ? hm.o() : null);
        int i = ebcVar.i;
        n86Var.setPadding(i, 0, i, ebcVar.k);
        n86Var.setText(ebcVar.m);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new b31(context, null, (byte) 8);
    }
}
