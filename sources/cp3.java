// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cp3 implements v5c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // v5c
    public final void b(i18 i18Var, int i, int i2) {
        i18Var.O(i);
    }

    @Override // v5c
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

    @Override // v5c
    public final /* synthetic */ void e(int i, i18 i18Var) {
        irb.b(this, i18Var, i);
    }

    @Override // v5c
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override // v5c
    public final void d(long j) {
    }

    @Override // v5c
    public final void g(np4 np4Var) {
    }

    @Override // v5c
    public final void a(long j, int i, int i2, int i3, u5c u5cVar) {
    }
}
