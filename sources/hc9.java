// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class hc9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final gc9 c;
    public static final gc9 d;
    public static final gc9 e;
    public static final gc9 f;
    public static final gc9 g;
    public static final gc9 h;
    public static final gc9 i;
    public static final gc9 j;
    public static final gc9 k;
    public static final gc9 l;
    public static final gc9 m;
    public static final gc9 n;
    public static final gc9 o;
    public static final gc9 p;
    public static final gc9 q;
    public static final gc9 r;
    public static final gc9 s;
    public static final gc9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = ic9.j(new DecelerateInterpolator(), 0, xw7.P3, xw7.P3, false);
        d = ic9.j(linearInterpolator, 0, xw7.P3, xw7.P3, false);
        e = ic9.j(new DecelerateInterpolator(), xw7.w3, xw7.P3, xw7.P3, false);
        f = ic9.j(new a73(0.7f, -0.6f, 0.4f, 1.0f), 0, xw7.d3, 560, false);
        g = ic9.j(new a73(0.7f, -0.6f, 0.4f, 1.0f), xw7.d3, 400, 560, true);
        h = ic9.j(new DecelerateInterpolator(), 0, xw7.f2, 560, false);
        i = ic9.j(new DecelerateInterpolator(), xw7.n3, 425, 560, false);
        a73 a73Var = a73.h;
        j = ic9.j(a73Var, 0, xw7.q5, 560, false);
        k = ic9.j(a73Var, 40, xw7.q5, 560, false);
        l = ic9.j(new DecelerateInterpolator(), 0, xw7.Y3, 560, false);
        m = ic9.j(a73Var, 0, 460, 560, false);
        n = ic9.j(a73Var, 0, xw7.v5, 560, false);
        o = ic9.j(new DecelerateInterpolator(), xw7.f2, xw7.Y3, 560, false);
        p = ic9.j(new DecelerateInterpolator(), xw7.d3, 480, 560, false);
        q = ic9.j(a73Var, 60, xw7.q5, 560, false);
        r = ic9.j(a73Var, 90, 380, 560, false);
        s = ic9.j(a73Var, xw7.u1, 440, 560, false);
        t = ic9.j(new DecelerateInterpolator(), xw7.d3, 460, 560, false);
    }
}
