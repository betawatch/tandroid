// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jx9 extends qg0 {
    public int d;

    @Override // qg0
    public final void b(ByteBuffer byteBuffer) {
        this.d = vwe.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && jx9.class == obj.getClass() && this.d == ((jx9) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
