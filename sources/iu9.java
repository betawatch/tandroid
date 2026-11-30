// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iu9 extends tf0 {
    public int d;

    @Override // tf0
    public final void b(ByteBuffer byteBuffer) {
        this.d = wse.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && iu9.class == obj.getClass() && this.d == ((iu9) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
