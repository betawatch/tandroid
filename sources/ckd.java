// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ckd implements js2, wu3 {
    @Override // js2
    public final Object X(rn2 rn2Var) {
        return new r74(rn2Var.e(rk7.class));
    }

    @Override // wu3
    public final od0 a(Context context, String str, vu3 vu3Var) {
        od0 od0Var = new od0();
        int a = vu3Var.a(context, str, true);
        od0Var.b = a;
        if (a != 0) {
            od0Var.c = 1;
            return od0Var;
        }
        int b = vu3Var.b(context, str);
        od0Var.a = b;
        if (b != 0) {
            od0Var.c = -1;
        }
        return od0Var;
    }
}
