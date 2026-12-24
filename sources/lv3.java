// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lv3 implements vmc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // vmc
    public final void b(ye8 ye8Var, int i, int i2) {
        ye8Var.O(i);
    }

    @Override // vmc
    public final int c(ec3 ec3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = ec3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // vmc
    public final /* synthetic */ void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override // vmc
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override // vmc
    public final void d(long j) {
    }

    @Override // vmc
    public final void g(ix4 ix4Var) {
    }

    @Override // vmc
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
    }
}
