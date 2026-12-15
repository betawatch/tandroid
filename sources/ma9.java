// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class ma9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final la9 c;
    public static final la9 d;
    public static final la9 e;
    public static final la9 f;
    public static final la9 g;
    public static final la9 h;
    public static final la9 i;
    public static final la9 j;
    public static final la9 k;
    public static final la9 l;
    public static final la9 m;
    public static final la9 n;
    public static final la9 o;
    public static final la9 p;
    public static final la9 q;
    public static final la9 r;
    public static final la9 s;
    public static final la9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = na9.j(new DecelerateInterpolator(), 0, uv7.O3, uv7.O3, false);
        d = na9.j(linearInterpolator, 0, uv7.O3, uv7.O3, false);
        e = na9.j(new DecelerateInterpolator(), uv7.w3, uv7.O3, uv7.O3, false);
        f = na9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), 0, uv7.d3, 560, false);
        g = na9.j(new f73(0.7f, -0.6f, 0.4f, 1.0f), uv7.d3, 400, 560, true);
        h = na9.j(new DecelerateInterpolator(), 0, uv7.f2, 560, false);
        i = na9.j(new DecelerateInterpolator(), uv7.n3, 425, 560, false);
        f73 f73Var = f73.h;
        j = na9.j(f73Var, 0, uv7.q5, 560, false);
        k = na9.j(f73Var, 40, uv7.q5, 560, false);
        l = na9.j(new DecelerateInterpolator(), 0, uv7.Y3, 560, false);
        m = na9.j(f73Var, 0, 460, 560, false);
        n = na9.j(f73Var, 0, uv7.v5, 560, false);
        o = na9.j(new DecelerateInterpolator(), uv7.f2, uv7.Y3, 560, false);
        p = na9.j(new DecelerateInterpolator(), uv7.d3, 480, 560, false);
        q = na9.j(f73Var, 60, uv7.q5, 560, false);
        r = na9.j(f73Var, 90, 380, 560, false);
        s = na9.j(f73Var, uv7.u1, 440, 560, false);
        t = na9.j(new DecelerateInterpolator(), uv7.d3, 460, 560, false);
    }
}
