// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nz9 extends bh0 {
    public int d;

    @Override // bh0
    public final void b(ByteBuffer byteBuffer) {
        this.d = cze.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && nz9.class == obj.getClass() && this.d == ((nz9) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
