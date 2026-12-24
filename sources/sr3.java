// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sr3 implements wec {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // wec
    public final void b(m88 m88Var, int i, int i2) {
        m88Var.O(i);
    }

    @Override // wec
    public final int c(p93 p93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = p93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // wec
    public final /* synthetic */ void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override // wec
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override // wec
    public final void d(long j) {
    }

    @Override // wec
    public final void g(is4 is4Var) {
    }

    @Override // wec
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
    }
}
