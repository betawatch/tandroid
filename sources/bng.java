// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class bng extends IOException {
    public static bng a() {
        return new bng("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static bng b() {
        return new bng("Failed to parse the message.");
    }
}
