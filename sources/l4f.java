// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class l4f extends IOException {
    public static l4f a() {
        return new l4f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static l4f b() {
        return new l4f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static l4f c() {
        return new l4f("Protocol message had invalid UTF-8.");
    }
}
