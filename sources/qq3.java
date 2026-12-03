// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qq3 implements u7c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // u7c
    public final void b(c38 c38Var, int i, int i2) {
        c38Var.O(i);
    }

    @Override // u7c
    public final int c(y83 y83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = y83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // u7c
    public final /* synthetic */ void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override // u7c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // u7c
    public final void d(long j) {
    }

    @Override // u7c
    public final void g(cr4 cr4Var) {
    }

    @Override // u7c
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
    }
}
