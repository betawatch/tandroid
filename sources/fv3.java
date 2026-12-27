// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fv3 implements z5e {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // z5e
    public final void b(te8 te8Var, int i, int i2) {
        te8Var.O(i);
    }

    @Override // z5e
    public final int c(wb3 wb3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = wb3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // z5e
    public final /* synthetic */ void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override // z5e
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override // z5e
    public final void d(long j) {
    }

    @Override // z5e
    public final void g(cx4 cx4Var) {
    }

    @Override // z5e
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
    }
}
