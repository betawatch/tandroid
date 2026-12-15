// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pr3 implements fcc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // fcc
    public final void b(t68 t68Var, int i, int i2) {
        t68Var.O(i);
    }

    @Override // fcc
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

    @Override // fcc
    public final /* synthetic */ void e(int i, t68 t68Var) {
        l4c.b(this, t68Var, i);
    }

    @Override // fcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // fcc
    public final void d(long j) {
    }

    @Override // fcc
    public final void g(is4 is4Var) {
    }

    @Override // fcc
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
    }
}
