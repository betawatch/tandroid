// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
