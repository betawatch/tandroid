// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class s2f extends IOException {
    public static s2f a() {
        return new s2f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static s2f b() {
        return new s2f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static s2f c() {
        return new s2f("Protocol message had invalid UTF-8.");
    }
}
