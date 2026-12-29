// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j49 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new j49());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        od6 od6Var = (od6) view;
        od6Var.setGravity(v6fVar.A);
        Object obj = v6fVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = v6fVar.H;
            ane.X(od6Var, intValue, obj2 instanceof ule ? (ule) obj2 : null);
        } else {
            zme zmeVar = ane.a;
            od6Var.setTag(R.id.theme_bind, null);
            od6Var.setTextColor((int) v6fVar.C);
        }
        od6Var.setTextSize(1, v6fVar.B);
        od6Var.setTypeface(v6fVar.r ? nm.o() : null);
        int i = v6fVar.i;
        od6Var.setPadding(i, 0, i, v6fVar.k);
        od6Var.setText(v6fVar.m);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ik(context, null, (byte) 9);
    }
}
