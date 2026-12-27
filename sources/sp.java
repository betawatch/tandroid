// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class sp {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final qp b = new qp("alpha", (byte) 0);
    public static final po c;
    public static final qp d;
    public static final qp e;
    public static final po f;
    public static final po g;
    public static final po h;

    static {
        new qp("color", (byte) 1);
        c = new po("currentAlpha", (byte) 1);
        d = new qp("alpha", (byte) 2);
        e = new qp("alpha", (byte) 3);
        f = new po("animationProgress", (byte) 2);
        g = new po("animationValue", (byte) 3);
        h = new po("clipProgress", (byte) 4);
    }
}
