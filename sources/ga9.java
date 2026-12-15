// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class ga9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final fa9 c;
    public static final fa9 d;
    public static final fa9 e;
    public static final fa9 f;
    public static final fa9 g;
    public static final fa9 h;
    public static final fa9 i;
    public static final fa9 j;
    public static final fa9 k;
    public static final fa9 l;
    public static final fa9 m;
    public static final fa9 n;
    public static final fa9 o;
    public static final fa9 p;
    public static final fa9 q;
    public static final fa9 r;
    public static final fa9 s;
    public static final fa9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ha9.j(new DecelerateInterpolator(), 0, ov7.O3, ov7.O3, false);
        d = ha9.j(linearInterpolator, 0, ov7.O3, ov7.O3, false);
        e = ha9.j(new DecelerateInterpolator(), ov7.w3, ov7.O3, ov7.O3, false);
        f = ha9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 0, ov7.d3, 560, false);
        g = ha9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), ov7.d3, 400, 560, true);
        h = ha9.j(new DecelerateInterpolator(), 0, ov7.f2, 560, false);
        i = ha9.j(new DecelerateInterpolator(), ov7.n3, 425, 560, false);
        f73 f73Var = f73.h;
        j = ha9.j(f73Var, 0, ov7.q5, 560, false);
        k = ha9.j(f73Var, 40, ov7.q5, 560, false);
        l = ha9.j(new DecelerateInterpolator(), 0, ov7.Y3, 560, false);
        m = ha9.j(f73Var, 0, 460, 560, false);
        n = ha9.j(f73Var, 0, ov7.v5, 560, false);
        o = ha9.j(new DecelerateInterpolator(), ov7.f2, ov7.Y3, 560, false);
        p = ha9.j(new DecelerateInterpolator(), ov7.d3, 480, 560, false);
        q = ha9.j(f73Var, 60, ov7.q5, 560, false);
        r = ha9.j(f73Var, 90, 380, 560, false);
        s = ha9.j(f73Var, ov7.u1, 440, 560, false);
        t = ha9.j(new DecelerateInterpolator(), ov7.d3, 460, 560, false);
    }
}
