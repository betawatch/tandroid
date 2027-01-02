// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gp3 implements p8f {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // p8f
    public final void b(r18 r18Var, int i, int i2) {
        r18Var.O(i);
    }

    @Override // p8f
    public final int c(h63 h63Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = h63Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p8f
    public final /* synthetic */ void e(int i, r18 r18Var) {
        dja.d(this, r18Var, i);
    }

    @Override // p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return c(h63Var, i, z);
    }

    @Override // p8f
    public final void d(long j) {
    }

    @Override // p8f
    public final void g(wo4 wo4Var) {
    }

    @Override // p8f
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
    }
}
