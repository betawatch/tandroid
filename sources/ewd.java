// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class ewd extends IOException {
    public static ewd a() {
        return new ewd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static ewd b() {
        return new ewd("Failed to parse the message.");
    }
}
