// default package

import java.io.IOException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class m0f extends IOException {
    public static m0f a() {
        return new m0f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static m0f b() {
        return new m0f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static m0f c() {
        return new m0f("Protocol message had invalid UTF-8.");
    }
}
