// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class go {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final eo b = new eo("alpha", (byte) 0);
    public static final dn c;
    public static final eo d;
    public static final eo e;
    public static final dn f;
    public static final dn g;
    public static final dn h;

    static {
        new eo("color", (byte) 1);
        c = new dn("currentAlpha", (byte) 1);
        d = new eo("alpha", (byte) 2);
        e = new eo("alpha", (byte) 3);
        f = new dn("animationProgress", (byte) 2);
        g = new dn("animationValue", (byte) 3);
        h = new dn("clipProgress", (byte) 4);
    }
}
