// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class r69 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final q69 c;
    public static final q69 d;
    public static final q69 e;
    public static final q69 f;
    public static final q69 g;
    public static final q69 h;
    public static final q69 i;
    public static final q69 j;
    public static final q69 k;
    public static final q69 l;
    public static final q69 m;
    public static final q69 n;
    public static final q69 o;
    public static final q69 p;
    public static final q69 q;
    public static final q69 r;
    public static final q69 s;
    public static final q69 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = s69.j(new DecelerateInterpolator(), 0, es7.O3, es7.O3, false);
        d = s69.j(linearInterpolator, 0, es7.O3, es7.O3, false);
        e = s69.j(new DecelerateInterpolator(), es7.w3, es7.O3, es7.O3, false);
        f = s69.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), 0, es7.d3, 560, false);
        g = s69.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), es7.d3, 400, 560, true);
        h = s69.j(new DecelerateInterpolator(), 0, es7.f2, 560, false);
        i = s69.j(new DecelerateInterpolator(), 210, 425, 560, false);
        j63 j63Var = j63.h;
        j = s69.j(j63Var, 0, es7.q5, 560, false);
        k = s69.j(j63Var, 40, es7.q5, 560, false);
        l = s69.j(new DecelerateInterpolator(), 0, es7.Y3, 560, false);
        m = s69.j(j63Var, 0, 460, 560, false);
        n = s69.j(j63Var, 0, es7.v5, 560, false);
        o = s69.j(new DecelerateInterpolator(), es7.f2, es7.Y3, 560, false);
        p = s69.j(new DecelerateInterpolator(), es7.d3, 480, 560, false);
        q = s69.j(j63Var, 60, es7.q5, 560, false);
        r = s69.j(j63Var, 90, 380, 560, false);
        s = s69.j(j63Var, es7.u1, 440, 560, false);
        t = s69.j(new DecelerateInterpolator(), es7.d3, 460, 560, false);
    }
}
