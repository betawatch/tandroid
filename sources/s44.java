// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class s44 {
    public static final t44 a;

    static {
        try {
            a = new t44();
        } catch (IOException e) {
            fv3.f("Unable to open emoji.pack", e);
        }
    }
}
