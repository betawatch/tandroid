// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rq3 implements v7c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // v7c
    public final void b(d38 d38Var, int i, int i2) {
        d38Var.O(i);
    }

    @Override // v7c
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

    @Override // v7c
    public final /* synthetic */ void e(int i, d38 d38Var) {
        zzb.b(this, d38Var, i);
    }

    @Override // v7c
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // v7c
    public final void d(long j) {
    }

    @Override // v7c
    public final void g(er4 er4Var) {
    }

    @Override // v7c
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
    }
}
