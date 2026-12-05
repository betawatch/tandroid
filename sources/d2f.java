// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class d2f extends IOException {
    public static d2f a() {
        return new d2f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static d2f b() {
        return new d2f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static d2f c() {
        return new d2f("Protocol message had invalid UTF-8.");
    }
}
