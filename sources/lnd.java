// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lnd {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final d16 e = d16.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final d16 f = d16.p(3, "dot", "sesame", "circle");
    public static final d16 g = d16.p(2, "filled", "open");
    public static final d16 h = d16.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public lnd(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
