// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class to {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final ro b = new ro("alpha", (byte) 0);
    public static final qn c;
    public static final ro d;
    public static final ro e;
    public static final qn f;
    public static final qn g;
    public static final qn h;

    static {
        new ro("color", (byte) 1);
        c = new qn("currentAlpha", (byte) 1);
        d = new ro("alpha", (byte) 2);
        e = new ro("alpha", (byte) 3);
        f = new qn("animationProgress", (byte) 2);
        g = new qn("animationValue", (byte) 3);
        h = new qn("clipProgress", (byte) 4);
    }
}
