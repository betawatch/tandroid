// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v0a extends bh0 {
    public int d;

    @Override // bh0
    public final void b(ByteBuffer byteBuffer) {
        this.d = g1f.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v0a.class == obj.getClass() && this.d == ((v0a) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
