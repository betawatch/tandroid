// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eu3 implements rkc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // rkc
    public final void b(jd8 jd8Var, int i, int i2) {
        jd8Var.O(i);
    }

    @Override // rkc
    public final int c(ab3 ab3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = ab3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // rkc
    public final /* synthetic */ void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override // rkc
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override // rkc
    public final void d(long j) {
    }

    @Override // rkc
    public final void g(ew4 ew4Var) {
    }

    @Override // rkc
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
    }
}
