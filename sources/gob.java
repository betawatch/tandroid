// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gob {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final wq5 e = wq5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final wq5 f = wq5.p(3, "dot", "sesame", "circle");
    public static final wq5 g = wq5.p(2, "filled", "open");
    public static final wq5 h = wq5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public gob(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
