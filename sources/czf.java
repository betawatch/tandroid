// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class czf implements ps2, jw3 {
    public /* synthetic */ czf(Context context) {
    }

    @Override // jw3
    public final qe0 a(Context context, String str, iw3 iw3Var) {
        qe0 qe0Var = new qe0();
        int a = iw3Var.a(context, str, true);
        qe0Var.b = a;
        if (a != 0) {
            qe0Var.c = 1;
            return qe0Var;
        }
        int b = iw3Var.b(context, str);
        qe0Var.a = b;
        if (b != 0) {
            qe0Var.c = -1;
        }
        return qe0Var;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        return new w84(un2Var.e(an7.class));
    }
}
