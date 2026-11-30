// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class cy3 {
    public static final dy3 a;

    static {
        try {
            a = new dy3();
        } catch (IOException e) {
            js3.f("Unable to open emoji.pack", e);
        }
    }
}
