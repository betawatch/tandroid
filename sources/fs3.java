// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fs3 implements e0f {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // e0f
    public final void b(r88 r88Var, int i, int i2) {
        r88Var.O(i);
    }

    @Override // e0f
    public final int c(a93 a93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = a93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // e0f
    public final /* synthetic */ void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override // e0f
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override // e0f
    public final void d(long j) {
    }

    @Override // e0f
    public final void g(et4 et4Var) {
    }

    @Override // e0f
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
    }
}
