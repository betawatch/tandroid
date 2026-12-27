// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class o44 {
    public static final p44 a;

    static {
        try {
            a = new p44();
        } catch (IOException e) {
            av3.e("Unable to open emoji.pack", e);
        }
    }
}
