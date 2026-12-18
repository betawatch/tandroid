// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class uo {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final so b = new so("alpha", (byte) 0);
    public static final qn c;
    public static final so d;
    public static final so e;
    public static final qn f;
    public static final qn g;
    public static final qn h;

    static {
        new so("color", (byte) 1);
        c = new qn("currentAlpha", (byte) 1);
        d = new so("alpha", (byte) 2);
        e = new so("alpha", (byte) 3);
        f = new qn("animationProgress", (byte) 2);
        g = new qn("animationValue", (byte) 3);
        h = new qn("clipProgress", (byte) 4);
    }
}
