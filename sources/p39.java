// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class p39 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final o39 c;
    public static final o39 d;
    public static final o39 e;
    public static final o39 f;
    public static final o39 g;
    public static final o39 h;
    public static final o39 i;
    public static final o39 j;
    public static final o39 k;
    public static final o39 l;
    public static final o39 m;
    public static final o39 n;
    public static final o39 o;
    public static final o39 p;
    public static final o39 q;
    public static final o39 r;
    public static final o39 s;
    public static final o39 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = q39.j(new DecelerateInterpolator(), 0, ep7.O3, ep7.O3, false);
        d = q39.j(linearInterpolator, 0, ep7.O3, ep7.O3, false);
        e = q39.j(new DecelerateInterpolator(), ep7.w3, ep7.O3, ep7.O3, false);
        f = q39.j(new t43(0.7f, -0.6f, 0.4f, 1.0f), 0, ep7.d3, 560, false);
        g = q39.j(new t43(0.7f, -0.6f, 0.4f, 1.0f), ep7.d3, 400, 560, true);
        h = q39.j(new DecelerateInterpolator(), 0, ep7.f2, 560, false);
        i = q39.j(new DecelerateInterpolator(), ep7.n3, 425, 560, false);
        t43 t43Var = t43.h;
        j = q39.j(t43Var, 0, ep7.q5, 560, false);
        k = q39.j(t43Var, 40, ep7.q5, 560, false);
        l = q39.j(new DecelerateInterpolator(), 0, ep7.Y3, 560, false);
        m = q39.j(t43Var, 0, 460, 560, false);
        n = q39.j(t43Var, 0, ep7.v5, 560, false);
        o = q39.j(new DecelerateInterpolator(), ep7.f2, ep7.Y3, 560, false);
        p = q39.j(new DecelerateInterpolator(), ep7.d3, 480, 560, false);
        q = q39.j(t43Var, 60, ep7.q5, 560, false);
        r = q39.j(t43Var, 90, 380, 560, false);
        s = q39.j(t43Var, ep7.u1, 440, 560, false);
        t = q39.j(new DecelerateInterpolator(), ep7.d3, 460, 560, false);
    }
}
