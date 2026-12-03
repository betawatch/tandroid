// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
