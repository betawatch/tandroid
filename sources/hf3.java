// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hf3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public hf3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public hf3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
