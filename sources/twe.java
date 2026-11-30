// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class twe extends IOException {
    public static twe a() {
        return new twe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static twe b() {
        return new twe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static twe c() {
        return new twe("Protocol message had invalid UTF-8.");
    }
}
