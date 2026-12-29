// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ob9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final nb9 c;
    public static final nb9 d;
    public static final nb9 e;
    public static final nb9 f;
    public static final nb9 g;
    public static final nb9 h;
    public static final nb9 i;
    public static final nb9 j;
    public static final nb9 k;
    public static final nb9 l;
    public static final nb9 m;
    public static final nb9 n;
    public static final nb9 o;
    public static final nb9 p;
    public static final nb9 q;
    public static final nb9 r;
    public static final nb9 s;
    public static final nb9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = pb9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = pb9.j(linearInterpolator, 0, 240, 240, false);
        e = pb9.j(new DecelerateInterpolator(), ex7.w3, 240, 240, false);
        f = pb9.j(new i63(0.7f, -0.6f, 0.4f, 1.0f), 0, ex7.d3, 560, false);
        g = pb9.j(new i63(0.7f, -0.6f, 0.4f, 1.0f), ex7.d3, 400, 560, true);
        h = pb9.j(new DecelerateInterpolator(), 0, ex7.f2, 560, false);
        i = pb9.j(new DecelerateInterpolator(), ex7.n3, 425, 560, false);
        i63 i63Var = i63.h;
        j = pb9.j(i63Var, 0, ex7.q5, 560, false);
        k = pb9.j(i63Var, 40, ex7.q5, 560, false);
        l = pb9.j(new DecelerateInterpolator(), 0, ex7.Y3, 560, false);
        m = pb9.j(i63Var, 0, 460, 560, false);
        n = pb9.j(i63Var, 0, ex7.v5, 560, false);
        o = pb9.j(new DecelerateInterpolator(), ex7.f2, ex7.Y3, 560, false);
        p = pb9.j(new DecelerateInterpolator(), ex7.d3, 480, 560, false);
        q = pb9.j(i63Var, 60, ex7.q5, 560, false);
        r = pb9.j(i63Var, 90, 380, 560, false);
        s = pb9.j(i63Var, ex7.u1, 440, 560, false);
        t = pb9.j(new DecelerateInterpolator(), ex7.d3, 460, 560, false);
    }
}
