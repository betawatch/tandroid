// default package

import java.nio.ByteBuffer;
import java.util.logging.Logger;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pdc extends tf0 {
    public ByteBuffer d;

    static {
        Logger.getLogger(pdc.class.getName());
    }

    @Override // tf0
    public final void b(ByteBuffer byteBuffer) {
        this.d = (ByteBuffer) byteBuffer.slice().limit(this.b);
    }

    public final String toString() {
        return "UnknownDescriptor{tag=" + this.a + ", sizeOfInstance=" + this.b + ", data=" + this.d + '}';
    }
}
