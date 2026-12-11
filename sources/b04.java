// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class b04 {
    public static final c04 a;

    static {
        try {
            a = new c04();
        } catch (IOException e) {
            fu3.e("Unable to open emoji.pack", e);
        }
    }
}
