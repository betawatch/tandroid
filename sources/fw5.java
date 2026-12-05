// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class fw5 extends IOException {
    public boolean a;

    public static fw5 a() {
        return new fw5("Protocol message had invalid UTF-8.");
    }

    public static ew5 b() {
        return new ew5("Protocol message tag had invalid wire type.");
    }

    public static fw5 c() {
        return new fw5("CodedInputStream encountered a malformed varint.");
    }

    public static fw5 d() {
        return new fw5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static fw5 e() {
        return new fw5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
