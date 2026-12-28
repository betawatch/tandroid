// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class es3 implements axe {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // axe
    public final void b(z68 z68Var, int i, int i2) {
        z68Var.O(i);
    }

    @Override // axe
    public final int c(z83 z83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = z83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // axe
    public final /* synthetic */ void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override // axe
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // axe
    public final void d(long j) {
    }

    @Override // axe
    public final void g(dt4 dt4Var) {
    }

    @Override // axe
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
    }
}
