// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nvb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final nv5 e = nv5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final nv5 f = nv5.p(3, "dot", "sesame", "circle");
    public static final nv5 g = nv5.p(2, "filled", "open");
    public static final nv5 h = nv5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public nvb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
