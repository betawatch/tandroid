// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d0a extends rh0 {
    public int d;

    @Override // rh0
    public final void b(ByteBuffer byteBuffer) {
        this.d = lph.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d0a.class == obj.getClass() && this.d == ((d0a) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
