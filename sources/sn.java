// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class sn {
    public static final OvershootInterpolator a = new OvershootInterpolator(1.9f);
    public static final qn b = new qn("alpha", (byte) 0);
    public static final qm c;
    public static final qn d;
    public static final qn e;
    public static final qm f;
    public static final qm g;
    public static final qm h;

    static {
        new qn("color", (byte) 1);
        c = new qm("currentAlpha", (byte) 1);
        d = new qn("alpha", (byte) 2);
        e = new qn("alpha", (byte) 3);
        f = new qm("animationProgress", (byte) 2);
        g = new qm("animationValue", (byte) 3);
        h = new qm("clipProgress", (byte) 4);
    }
}
