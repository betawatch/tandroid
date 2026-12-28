// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class hrh extends IOException {
    public static hrh a() {
        return new hrh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static hrh b() {
        return new hrh("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static hrh c() {
        return new hrh("Protocol message had invalid UTF-8.");
    }
}
