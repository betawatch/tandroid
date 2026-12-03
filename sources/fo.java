// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class fo {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final co b = new co("alpha", (byte) 0);
    public static final cn c;
    public static final co d;
    public static final co e;
    public static final cn f;
    public static final cn g;
    public static final cn h;

    static {
        new co("color", (byte) 1);
        c = new cn("currentAlpha", (byte) 1);
        d = new co("alpha", (byte) 2);
        e = new co("alpha", (byte) 3);
        f = new cn("animationProgress", (byte) 2);
        g = new cn("animationValue", (byte) 3);
        h = new cn("clipProgress", (byte) 4);
    }
}
