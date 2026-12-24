// default package

import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class s04 {
    public static final t04 a;

    static {
        try {
            a = new t04();
        } catch (IOException e) {
            xu3.f("Unable to open emoji.pack", e);
        }
    }
}
