// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class j89 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final i89 c;
    public static final i89 d;
    public static final i89 e;
    public static final i89 f;
    public static final i89 g;
    public static final i89 h;
    public static final i89 i;
    public static final i89 j;
    public static final i89 k;
    public static final i89 l;
    public static final i89 m;
    public static final i89 n;
    public static final i89 o;
    public static final i89 p;
    public static final i89 q;
    public static final i89 r;
    public static final i89 s;
    public static final i89 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = k89.j(new DecelerateInterpolator(), 0, yt7.O3, yt7.O3, false);
        d = k89.j(linearInterpolator, 0, yt7.O3, yt7.O3, false);
        e = k89.j(new DecelerateInterpolator(), yt7.w3, yt7.O3, yt7.O3, false);
        f = k89.j(new n63(0.7f, -0.6f, 0.4f, 1.0f), 0, yt7.d3, 560, false);
        g = k89.j(new n63(0.7f, -0.6f, 0.4f, 1.0f), yt7.d3, 400, 560, true);
        h = k89.j(new DecelerateInterpolator(), 0, yt7.f2, 560, false);
        i = k89.j(new DecelerateInterpolator(), yt7.n3, 425, 560, false);
        n63 n63Var = n63.h;
        j = k89.j(n63Var, 0, yt7.q5, 560, false);
        k = k89.j(n63Var, 40, yt7.q5, 560, false);
        l = k89.j(new DecelerateInterpolator(), 0, yt7.Y3, 560, false);
        m = k89.j(n63Var, 0, 460, 560, false);
        n = k89.j(n63Var, 0, yt7.v5, 560, false);
        o = k89.j(new DecelerateInterpolator(), yt7.f2, yt7.Y3, 560, false);
        p = k89.j(new DecelerateInterpolator(), yt7.d3, 480, 560, false);
        q = k89.j(n63Var, 60, yt7.q5, 560, false);
        r = k89.j(n63Var, 90, 380, 560, false);
        s = k89.j(n63Var, yt7.u1, 440, 560, false);
        t = k89.j(new DecelerateInterpolator(), yt7.d3, 460, 560, false);
    }
}
