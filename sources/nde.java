// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class nde extends IOException {
    public static nde a() {
        return new nde("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static nde b() {
        return new nde("Failed to parse the message.");
    }
}
