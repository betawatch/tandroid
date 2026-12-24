// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class npd implements mv2, qz3 {
    public /* synthetic */ npd(Context context) {
    }

    @Override // qz3
    public final lf0 a(Context context, String str, pz3 pz3Var) {
        lf0 lf0Var = new lf0();
        int a = pz3Var.a(context, str, true);
        lf0Var.b = a;
        if (a != 0) {
            lf0Var.c = 1;
            return lf0Var;
        }
        int b = pz3Var.b(context, str);
        lf0Var.a = b;
        if (b != 0) {
            lf0Var.c = -1;
        }
        return lf0Var;
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        return new sc4(rq2Var.c(hu7.class));
    }
}
