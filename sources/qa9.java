// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qa9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new qa9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        tj6 tj6Var = (tj6) view;
        tj6Var.setGravity(yrcVar.A);
        Object obj = yrcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = yrcVar.H;
            f8c.X(tj6Var, intValue, obj2 instanceof z6c ? (z6c) obj2 : null);
        } else {
            e8c e8cVar = f8c.a;
            tj6Var.setTag(R.id.theme_bind, null);
            tj6Var.setTextColor((int) yrcVar.C);
        }
        tj6Var.setTextSize(1, yrcVar.B);
        tj6Var.setTypeface(yrcVar.r ? cn.o() : null);
        int i = yrcVar.i;
        tj6Var.setPadding(i, 0, i, yrcVar.k);
        tj6Var.setText(yrcVar.m);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new a51(context, null, (byte) 7);
    }
}
