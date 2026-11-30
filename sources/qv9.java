// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qv9 extends tf0 {
    public int d;

    @Override // tf0
    public final void b(ByteBuffer byteBuffer) {
        this.d = tue.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qv9.class == obj.getClass() && this.d == ((qv9) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
