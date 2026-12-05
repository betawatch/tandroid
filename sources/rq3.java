// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rq3 implements j9c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // j9c
    public final void b(l48 l48Var, int i, int i2) {
        l48Var.O(i);
    }

    @Override // j9c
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

    @Override // j9c
    public final /* synthetic */ void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override // j9c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // j9c
    public final void d(long j) {
    }

    @Override // j9c
    public final void g(mr4 mr4Var) {
    }

    @Override // j9c
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
    }
}
