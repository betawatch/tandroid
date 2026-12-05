// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qsb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final dt5 e = dt5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final dt5 f = dt5.p(3, "dot", "sesame", "circle");
    public static final dt5 g = dt5.p(2, "filled", "open");
    public static final dt5 h = dt5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public qsb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
