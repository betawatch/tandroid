// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class to {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final ro b = new ro("alpha", (byte) 0);
    public static final pn c;
    public static final ro d;
    public static final ro e;
    public static final pn f;
    public static final pn g;
    public static final pn h;

    static {
        new ro("color", (byte) 1);
        c = new pn("currentAlpha", (byte) 1);
        d = new ro("alpha", (byte) 2);
        e = new ro("alpha", (byte) 3);
        f = new pn("animationProgress", (byte) 2);
        g = new pn("animationValue", (byte) 3);
        h = new pn("clipProgress", (byte) 4);
    }
}
