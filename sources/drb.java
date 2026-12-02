// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class drb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final vs5 e = vs5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final vs5 f = vs5.p(3, "dot", "sesame", "circle");
    public static final vs5 g = vs5.p(2, "filled", "open");
    public static final vs5 h = vs5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public drb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
