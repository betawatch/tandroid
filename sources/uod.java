// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uod {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final f16 e = f16.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final f16 f = f16.p(3, "dot", "sesame", "circle");
    public static final f16 g = f16.p(2, "filled", "open");
    public static final f16 h = f16.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public uod(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
