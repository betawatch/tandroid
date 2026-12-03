// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class q69 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final p69 c;
    public static final p69 d;
    public static final p69 e;
    public static final p69 f;
    public static final p69 g;
    public static final p69 h;
    public static final p69 i;
    public static final p69 j;
    public static final p69 k;
    public static final p69 l;
    public static final p69 m;
    public static final p69 n;
    public static final p69 o;
    public static final p69 p;
    public static final p69 q;
    public static final p69 r;
    public static final p69 s;
    public static final p69 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = r69.j(new DecelerateInterpolator(), 0, ds7.O3, ds7.O3, false);
        d = r69.j(linearInterpolator, 0, ds7.O3, ds7.O3, false);
        e = r69.j(new DecelerateInterpolator(), ds7.w3, ds7.O3, ds7.O3, false);
        f = r69.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), 0, ds7.d3, 560, false);
        g = r69.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), ds7.d3, 400, 560, true);
        h = r69.j(new DecelerateInterpolator(), 0, ds7.f2, 560, false);
        i = r69.j(new DecelerateInterpolator(), 210, 425, 560, false);
        j63 j63Var = j63.h;
        j = r69.j(j63Var, 0, ds7.q5, 560, false);
        k = r69.j(j63Var, 40, ds7.q5, 560, false);
        l = r69.j(new DecelerateInterpolator(), 0, ds7.Y3, 560, false);
        m = r69.j(j63Var, 0, 460, 560, false);
        n = r69.j(j63Var, 0, ds7.v5, 560, false);
        o = r69.j(new DecelerateInterpolator(), ds7.f2, ds7.Y3, 560, false);
        p = r69.j(new DecelerateInterpolator(), ds7.d3, 480, 560, false);
        q = r69.j(j63Var, 60, ds7.q5, 560, false);
        r = r69.j(j63Var, 90, 380, 560, false);
        s = r69.j(j63Var, ds7.u1, 440, 560, false);
        t = r69.j(new DecelerateInterpolator(), ds7.d3, 460, 560, false);
    }
}
