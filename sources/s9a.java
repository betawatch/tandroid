// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s9a extends ki0 {
    public int d;

    @Override // ki0
    public final void b(ByteBuffer byteBuffer) {
        this.d = ayg.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && s9a.class == obj.getClass() && this.d == ((s9a) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
