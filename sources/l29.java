// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l29 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new l29());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ic6 ic6Var = (ic6) view;
        ic6Var.setGravity(sgcVar.A);
        Object obj = sgcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = sgcVar.H;
            lxb.X(ic6Var, intValue, obj2 instanceof iwb ? (iwb) obj2 : null);
        } else {
            kxb kxbVar = lxb.a;
            ic6Var.setTag(R.id.theme_bind, null);
            ic6Var.setTextColor((int) sgcVar.C);
        }
        ic6Var.setTextSize(1, sgcVar.B);
        ic6Var.setTypeface(sgcVar.r ? bm.o() : null);
        int i = sgcVar.i;
        ic6Var.setPadding(i, 0, i, sgcVar.k);
        ic6Var.setText(sgcVar.m);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new k31(context, null, (byte) 7);
    }
}
