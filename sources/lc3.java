// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lc3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public lc3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public lc3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
