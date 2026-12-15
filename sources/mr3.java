// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mr3 implements wbc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // wbc
    public final void b(p68 p68Var, int i, int i2) {
        p68Var.O(i);
    }

    @Override // wbc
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

    @Override // wbc
    public final /* synthetic */ void e(int i, p68 p68Var) {
        c4c.b(this, p68Var, i);
    }

    @Override // wbc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // wbc
    public final void d(long j) {
    }

    @Override // wbc
    public final void g(fs4 fs4Var) {
    }

    @Override // wbc
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
    }
}
