// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mod implements et2, vv3 {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new p84(mo2Var.e(cn7.class));
    }

    @Override // vv3
    public final ae0 a(Context context, String str, uv3 uv3Var) {
        ae0 ae0Var = new ae0();
        int a = uv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = uv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
