// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class a89 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final z79 c;
    public static final z79 d;
    public static final z79 e;
    public static final z79 f;
    public static final z79 g;
    public static final z79 h;
    public static final z79 i;
    public static final z79 j;
    public static final z79 k;
    public static final z79 l;
    public static final z79 m;
    public static final z79 n;
    public static final z79 o;
    public static final z79 p;
    public static final z79 q;
    public static final z79 r;
    public static final z79 s;
    public static final z79 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = b89.j(new DecelerateInterpolator(), 0, rt7.O3, rt7.O3, false);
        d = b89.j(linearInterpolator, 0, rt7.O3, rt7.O3, false);
        e = b89.j(new DecelerateInterpolator(), rt7.w3, rt7.O3, rt7.O3, false);
        f = b89.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), 0, rt7.d3, 560, false);
        g = b89.j(new j63(0.7f, -0.6f, 0.4f, 1.0f), rt7.d3, 400, 560, true);
        h = b89.j(new DecelerateInterpolator(), 0, rt7.f2, 560, false);
        i = b89.j(new DecelerateInterpolator(), rt7.n3, 425, 560, false);
        j63 j63Var = j63.h;
        j = b89.j(j63Var, 0, rt7.q5, 560, false);
        k = b89.j(j63Var, 40, rt7.q5, 560, false);
        l = b89.j(new DecelerateInterpolator(), 0, rt7.Y3, 560, false);
        m = b89.j(j63Var, 0, 460, 560, false);
        n = b89.j(j63Var, 0, rt7.v5, 560, false);
        o = b89.j(new DecelerateInterpolator(), rt7.f2, rt7.Y3, 560, false);
        p = b89.j(new DecelerateInterpolator(), rt7.d3, 480, 560, false);
        q = b89.j(j63Var, 60, rt7.q5, 560, false);
        r = b89.j(j63Var, 90, 380, 560, false);
        s = b89.j(j63Var, rt7.u1, 440, 560, false);
        t = b89.j(new DecelerateInterpolator(), rt7.d3, 460, 560, false);
    }
}
