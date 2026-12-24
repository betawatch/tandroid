// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class bj9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final aj9 c;
    public static final aj9 d;
    public static final aj9 e;
    public static final aj9 f;
    public static final aj9 g;
    public static final aj9 h;
    public static final aj9 i;
    public static final aj9 j;
    public static final aj9 k;
    public static final aj9 l;
    public static final aj9 m;
    public static final aj9 n;
    public static final aj9 o;
    public static final aj9 p;
    public static final aj9 q;
    public static final aj9 r;
    public static final aj9 s;
    public static final aj9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = cj9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = cj9.j(linearInterpolator, 0, 240, 240, false);
        e = cj9.j(new DecelerateInterpolator(), j38.w3, 240, 240, false);
        f = cj9.j(new m93(0.7f, -0.6f, 0.4f, 1.0f), 0, j38.d3, 560, false);
        g = cj9.j(new m93(0.7f, -0.6f, 0.4f, 1.0f), j38.d3, 400, 560, true);
        h = cj9.j(new DecelerateInterpolator(), 0, j38.f2, 560, false);
        i = cj9.j(new DecelerateInterpolator(), j38.n3, 425, 560, false);
        m93 m93Var = m93.h;
        j = cj9.j(m93Var, 0, j38.q5, 560, false);
        k = cj9.j(m93Var, 40, j38.q5, 560, false);
        l = cj9.j(new DecelerateInterpolator(), 0, j38.Y3, 560, false);
        m = cj9.j(m93Var, 0, 460, 560, false);
        n = cj9.j(m93Var, 0, j38.v5, 560, false);
        o = cj9.j(new DecelerateInterpolator(), j38.f2, j38.Y3, 560, false);
        p = cj9.j(new DecelerateInterpolator(), j38.d3, 480, 560, false);
        q = cj9.j(m93Var, 60, j38.q5, 560, false);
        r = cj9.j(m93Var, 90, 380, 560, false);
        s = cj9.j(m93Var, j38.u1, 440, 560, false);
        t = cj9.j(new DecelerateInterpolator(), j38.d3, 460, 560, false);
    }
}
