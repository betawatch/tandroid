// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class kqb {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final as5 e = as5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final as5 f = as5.p(3, "dot", "sesame", "circle");
    public static final as5 g = as5.p(2, "filled", "open");
    public static final as5 h = as5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public kqb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
