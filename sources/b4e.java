// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class b4e extends IOException {
    public static b4e a() {
        return new b4e("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static b4e b() {
        return new b4e("Failed to parse the message.");
    }
}
