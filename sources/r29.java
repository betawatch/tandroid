// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r29 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new r29());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        kd6 kd6Var = (kd6) view;
        kd6Var.setGravity(d3fVar.A);
        Object obj = d3fVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = d3fVar.H;
            cke.X(kd6Var, intValue, obj2 instanceof wie ? (wie) obj2 : null);
        } else {
            bke bkeVar = cke.a;
            kd6Var.setTag(R.id.theme_bind, null);
            kd6Var.setTextColor((int) d3fVar.C);
        }
        kd6Var.setTextSize(1, d3fVar.B);
        kd6Var.setTypeface(d3fVar.r ? nm.o() : null);
        int i = d3fVar.i;
        kd6Var.setPadding(i, 0, i, d3fVar.k);
        kd6Var.setText(d3fVar.m);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ik(context, null, (byte) 9);
    }
}
