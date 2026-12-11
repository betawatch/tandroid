// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class f99 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final e99 c;
    public static final e99 d;
    public static final e99 e;
    public static final e99 f;
    public static final e99 g;
    public static final e99 h;
    public static final e99 i;
    public static final e99 j;
    public static final e99 k;
    public static final e99 l;
    public static final e99 m;
    public static final e99 n;
    public static final e99 o;
    public static final e99 p;
    public static final e99 q;
    public static final e99 r;
    public static final e99 s;
    public static final e99 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = g99.j(new DecelerateInterpolator(), 0, ru7.O3, ru7.O3, false);
        d = g99.j(linearInterpolator, 0, ru7.O3, ru7.O3, false);
        e = g99.j(new DecelerateInterpolator(), ru7.w3, ru7.O3, ru7.O3, false);
        f = g99.j(new r63(0.7f, -0.6f, 0.4f, 1.0f), 0, ru7.d3, 560, false);
        g = g99.j(new r63(0.7f, -0.6f, 0.4f, 1.0f), ru7.d3, 400, 560, true);
        h = g99.j(new DecelerateInterpolator(), 0, ru7.f2, 560, false);
        i = g99.j(new DecelerateInterpolator(), ru7.n3, 425, 560, false);
        r63 r63Var = r63.h;
        j = g99.j(r63Var, 0, ru7.q5, 560, false);
        k = g99.j(r63Var, 40, ru7.q5, 560, false);
        l = g99.j(new DecelerateInterpolator(), 0, ru7.Y3, 560, false);
        m = g99.j(r63Var, 0, 460, 560, false);
        n = g99.j(r63Var, 0, ru7.v5, 560, false);
        o = g99.j(new DecelerateInterpolator(), ru7.f2, ru7.Y3, 560, false);
        p = g99.j(new DecelerateInterpolator(), ru7.d3, 480, 560, false);
        q = g99.j(r63Var, 60, ru7.q5, 560, false);
        r = g99.j(r63Var, 90, 380, 560, false);
        s = g99.j(r63Var, ru7.u1, 440, 560, false);
        t = g99.j(new DecelerateInterpolator(), ru7.d3, 460, 560, false);
    }
}
