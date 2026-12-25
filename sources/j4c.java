// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j4c {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final j16 e = j16.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final j16 f = j16.p(3, "dot", "sesame", "circle");
    public static final j16 g = j16.p(2, "filled", "open");
    public static final j16 h = j16.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public j4c(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
