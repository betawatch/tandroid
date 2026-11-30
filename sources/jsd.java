// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class jsd extends IOException {
    public static jsd a() {
        return new jsd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static jsd b() {
        return new jsd("Failed to parse the message.");
    }
}
