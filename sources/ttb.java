// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ttb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final ou5 e = ou5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final ou5 f = ou5.p(3, "dot", "sesame", "circle");
    public static final ou5 g = ou5.p(2, "filled", "open");
    public static final ou5 h = ou5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public ttb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
