// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bkd implements ks2, xu3 {
    @Override // ks2
    public final Object X(sn2 sn2Var) {
        return new s74(sn2Var.e(rk7.class));
    }

    @Override // xu3
    public final pd0 a(Context context, String str, wu3 wu3Var) {
        pd0 pd0Var = new pd0();
        int a = wu3Var.a(context, str, true);
        pd0Var.b = a;
        if (a != 0) {
            pd0Var.c = 1;
            return pd0Var;
        }
        int b = wu3Var.b(context, str);
        pd0Var.a = b;
        if (b != 0) {
            pd0Var.c = -1;
        }
        return pd0Var;
    }
}
