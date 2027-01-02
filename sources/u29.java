// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class u29 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final t29 c;
    public static final t29 d;
    public static final t29 e;
    public static final t29 f;
    public static final t29 g;
    public static final t29 h;
    public static final t29 i;
    public static final t29 j;
    public static final t29 k;
    public static final t29 l;
    public static final t29 m;
    public static final t29 n;
    public static final t29 o;
    public static final t29 p;
    public static final t29 q;
    public static final t29 r;
    public static final t29 s;
    public static final t29 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = v29.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = v29.j(linearInterpolator, 0, 240, 240, false);
        e = v29.j(new DecelerateInterpolator(), jq7.w3, 240, 240, false);
        f = v29.j(new q33(0.7f, -0.6f, 0.4f, 1.0f), 0, jq7.d3, 560, false);
        g = v29.j(new q33(0.7f, -0.6f, 0.4f, 1.0f), jq7.d3, 400, 560, true);
        h = v29.j(new DecelerateInterpolator(), 0, jq7.f2, 560, false);
        i = v29.j(new DecelerateInterpolator(), jq7.n3, 425, 560, false);
        q33 q33Var = q33.h;
        j = v29.j(q33Var, 0, jq7.q5, 560, false);
        k = v29.j(q33Var, 40, jq7.q5, 560, false);
        l = v29.j(new DecelerateInterpolator(), 0, jq7.Y3, 560, false);
        m = v29.j(q33Var, 0, 460, 560, false);
        n = v29.j(q33Var, 0, jq7.v5, 560, false);
        o = v29.j(new DecelerateInterpolator(), jq7.f2, jq7.Y3, 560, false);
        p = v29.j(new DecelerateInterpolator(), jq7.d3, 480, 560, false);
        q = v29.j(q33Var, 60, jq7.q5, 560, false);
        r = v29.j(q33Var, 90, 380, 560, false);
        s = v29.j(q33Var, jq7.u1, 440, 560, false);
        t = v29.j(new DecelerateInterpolator(), jq7.d3, 460, 560, false);
    }
}
