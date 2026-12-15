// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class or3 implements dcc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // dcc
    public final void b(s68 s68Var, int i, int i2) {
        s68Var.O(i);
    }

    @Override // dcc
    public final int c(u93 u93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = u93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // dcc
    public final /* synthetic */ void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override // dcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // dcc
    public final void d(long j) {
    }

    @Override // dcc
    public final void g(hs4 hs4Var) {
    }

    @Override // dcc
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
    }
}
