// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s2a extends bh0 {
    public int d;

    @Override // bh0
    public final void b(ByteBuffer byteBuffer) {
        this.d = q4f.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && s2a.class == obj.getClass() && this.d == ((s2a) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
