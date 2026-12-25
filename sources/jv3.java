// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jv3 implements llc {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // llc
    public final void b(yd8 yd8Var, int i, int i2) {
        yd8Var.O(i);
    }

    @Override // llc
    public final int c(cc3 cc3Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = cc3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // llc
    public final /* synthetic */ void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override // llc
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override // llc
    public final void d(long j) {
    }

    @Override // llc
    public final void g(gx4 gx4Var) {
    }

    @Override // llc
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
    }
}
