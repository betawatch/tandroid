// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
