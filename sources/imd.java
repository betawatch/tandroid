// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class imd implements ss2, ev3 {
    @Override // ev3
    public final zd0 a(Context context, String str, dv3 dv3Var) {
        zd0 zd0Var = new zd0();
        int a = dv3Var.a(context, str, true);
        zd0Var.b = a;
        if (a != 0) {
            zd0Var.c = 1;
            return zd0Var;
        }
        int b = dv3Var.b(context, str);
        zd0Var.a = b;
        if (b != 0) {
            zd0Var.c = -1;
        }
        return zd0Var;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        return new y74(ao2Var.c(bm7.class));
    }
}
