// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gf3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public gf3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public gf3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
