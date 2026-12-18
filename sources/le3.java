// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class le3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public le3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public le3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
