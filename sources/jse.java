// default package

import java.util.regex.Pattern;
import org.telegram.messenger.voip.CallAudioDevice;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jse {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final jq5 e = jq5.p(2, CallAudioDevice.NAME_AUTO, "none");
    public static final jq5 f = jq5.p(3, "dot", "sesame", "circle");
    public static final jq5 g = jq5.p(2, "filled", "open");
    public static final jq5 h = jq5.p(3, "after", "before", "outside");
    public final int a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public jse(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
