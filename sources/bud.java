// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class bud extends IOException {
    public static bud a() {
        return new bud("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static bud b() {
        return new bud("Failed to parse the message.");
    }
}
