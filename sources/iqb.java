// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class iqb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final bs5 e = bs5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final bs5 f = bs5.p(3, "dot", "sesame", "circle");
    public static final bs5 g = bs5.p(2, "filled", "open");
    public static final bs5 h = bs5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public iqb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
