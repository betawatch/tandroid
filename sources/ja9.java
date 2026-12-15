// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ja9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final ia9 c;
    public static final ia9 d;
    public static final ia9 e;
    public static final ia9 f;
    public static final ia9 g;
    public static final ia9 h;
    public static final ia9 i;
    public static final ia9 j;
    public static final ia9 k;
    public static final ia9 l;
    public static final ia9 m;
    public static final ia9 n;
    public static final ia9 o;
    public static final ia9 p;
    public static final ia9 q;
    public static final ia9 r;
    public static final ia9 s;
    public static final ia9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ka9.j(new DecelerateInterpolator(), 0, rv7.O3, rv7.O3, false);
        d = ka9.j(linearInterpolator, 0, rv7.O3, rv7.O3, false);
        e = ka9.j(new DecelerateInterpolator(), rv7.w3, rv7.O3, rv7.O3, false);
        f = ka9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 0, rv7.d3, 560, false);
        g = ka9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), rv7.d3, 400, 560, true);
        h = ka9.j(new DecelerateInterpolator(), 0, rv7.f2, 560, false);
        i = ka9.j(new DecelerateInterpolator(), rv7.n3, 425, 560, false);
        f73 f73Var = f73.h;
        j = ka9.j(f73Var, 0, rv7.q5, 560, false);
        k = ka9.j(f73Var, 40, rv7.q5, 560, false);
        l = ka9.j(new DecelerateInterpolator(), 0, rv7.Y3, 560, false);
        m = ka9.j(f73Var, 0, 460, 560, false);
        n = ka9.j(f73Var, 0, rv7.v5, 560, false);
        o = ka9.j(new DecelerateInterpolator(), rv7.f2, rv7.Y3, 560, false);
        p = ka9.j(new DecelerateInterpolator(), rv7.d3, 480, 560, false);
        q = ka9.j(f73Var, 60, rv7.q5, 560, false);
        r = ka9.j(f73Var, 90, 380, 560, false);
        s = ka9.j(f73Var, rv7.u1, 440, 560, false);
        t = ka9.j(new DecelerateInterpolator(), rv7.d3, 460, 560, false);
    }
}
