// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ix9 extends qg0 {
    public int d;

    @Override // qg0
    public final void b(ByteBuffer byteBuffer) {
        this.d = uwe.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ix9.class == obj.getClass() && this.d == ((ix9) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
