// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j39 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new j39());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        id6 id6Var = (id6) view;
        id6Var.setGravity(kicVar.A);
        Object obj = kicVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = kicVar.H;
            izb.X(id6Var, intValue, obj2 instanceof cyb ? (cyb) obj2 : null);
        } else {
            hzb hzbVar = izb.a;
            id6Var.setTag(R.id.theme_bind, null);
            id6Var.setTextColor((int) kicVar.C);
        }
        id6Var.setTextSize(1, kicVar.B);
        id6Var.setTypeface(kicVar.r ? bm.o() : null);
        int i = kicVar.i;
        id6Var.setPadding(i, 0, i, kicVar.k);
        id6Var.setText(kicVar.m);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new k31(context, null, (byte) 7);
    }
}
