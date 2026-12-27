// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ev3 implements m4e {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // m4e
    public final void b(td8 td8Var, int i, int i2) {
        td8Var.O(i);
    }

    @Override // m4e
    public final int c(vb3 vb3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = vb3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // m4e
    public final /* synthetic */ void e(int i, td8 td8Var) {
        uwb.e(this, td8Var, i);
    }

    @Override // m4e
    public final int f(vb3 vb3Var, int i, boolean z) {
        return c(vb3Var, i, z);
    }

    @Override // m4e
    public final void d(long j) {
    }

    @Override // m4e
    public final void g(bx4 bx4Var) {
    }

    @Override // m4e
    public final void a(long j, int i, int i2, int i3, l4e l4eVar) {
    }
}
