// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jvb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final kv5 e = kv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final kv5 f = kv5.p(3, "dot", "sesame", "circle");
    public static final kv5 g = kv5.p(2, "filled", "open");
    public static final kv5 h = kv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public jvb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
