// default package

import java.io.IOException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class pze extends IOException {
    public static pze a() {
        return new pze("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static pze b() {
        return new pze("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static pze c() {
        return new pze("Protocol message had invalid UTF-8.");
    }
}
