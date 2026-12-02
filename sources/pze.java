// default package

import java.io.IOException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
