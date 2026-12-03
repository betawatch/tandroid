// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
