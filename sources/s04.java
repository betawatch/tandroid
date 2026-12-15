// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class s04 {
    public static final t04 a;

    static {
        try {
            a = new t04();
        } catch (IOException e) {
            wu3.f("Unable to open emoji.pack", e);
        }
    }
}
