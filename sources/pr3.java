// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pr3 implements hcc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // hcc
    public final void b(v68 v68Var, int i, int i2) {
        v68Var.O(i);
    }

    @Override // hcc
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

    @Override // hcc
    public final /* synthetic */ void e(int i, v68 v68Var) {
        n4c.b(this, v68Var, i);
    }

    @Override // hcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // hcc
    public final void d(long j) {
    }

    @Override // hcc
    public final void g(is4 is4Var) {
    }

    @Override // hcc
    public final void a(long j, int i, int i2, int i3, gcc gccVar) {
    }
}
