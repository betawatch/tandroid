// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qq3 implements v7c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // v7c
    public final void b(d38 d38Var, int i, int i2) {
        d38Var.O(i);
    }

    @Override // v7c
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

    @Override // v7c
    public final /* synthetic */ void e(int i, d38 d38Var) {
        utb.b(this, d38Var, i);
    }

    @Override // v7c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // v7c
    public final void d(long j) {
    }

    @Override // v7c
    public final void g(dr4 dr4Var) {
    }

    @Override // v7c
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
    }
}
