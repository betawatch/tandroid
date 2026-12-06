// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class lo {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final jo b = new jo("alpha", (byte) 0);
    public static final in c;
    public static final jo d;
    public static final jo e;
    public static final in f;
    public static final in g;
    public static final in h;

    static {
        new jo("color", (byte) 1);
        c = new in("currentAlpha", (byte) 1);
        d = new jo("alpha", (byte) 2);
        e = new jo("alpha", (byte) 3);
        f = new in("animationProgress", (byte) 2);
        g = new in("animationValue", (byte) 3);
        h = new in("clipProgress", (byte) 4);
    }
}
