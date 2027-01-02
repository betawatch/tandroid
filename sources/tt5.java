// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class tt5 extends IOException {
    public boolean a;

    public static tt5 a() {
        return new tt5("Protocol message had invalid UTF-8.");
    }

    public static st5 b() {
        return new st5("Protocol message tag had invalid wire type.");
    }

    public static tt5 c() {
        return new tt5("CodedInputStream encountered a malformed varint.");
    }

    public static tt5 d() {
        return new tt5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static tt5 e() {
        return new tt5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
