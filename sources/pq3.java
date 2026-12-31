// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pq3 implements m8f {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // m8f
    public final void b(h48 h48Var, int i, int i2) {
        h48Var.O(i);
    }

    @Override // m8f
    public final int c(l73 l73Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = l73Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // m8f
    public final /* synthetic */ void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override // m8f
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override // m8f
    public final void d(long j) {
    }

    @Override // m8f
    public final void g(qq4 qq4Var) {
    }

    @Override // m8f
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
    }
}
