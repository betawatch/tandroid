// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sn5 implements t73 {
    public final t73 a;
    public final int b;
    public final oz8 c;
    public final byte[] d;
    public int e;

    public sn5(t73 t73Var, int i, oz8 oz8Var) {
        u0f.f(i > 0);
        this.a = t73Var;
        this.b = i;
        this.c = oz8Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // t73
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        this.a.addTransferListener(t6cVar);
    }

    @Override // t73
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // t73
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // t73
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // t73
    public final long open(z73 z73Var) {
        throw new UnsupportedOperationException();
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        t73 t73Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (t73Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & lq7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = t73Var.read(bArr3, i4, i6);
                        if (read != -1) {
                            i4 += read;
                            i6 -= read;
                        }
                    }
                    while (true) {
                        if (i5 <= 0) {
                            break;
                        }
                        if (bArr3[i5 - 1] == 0) {
                            i5--;
                        } else {
                            i18 i18Var = new i18(i5, bArr3);
                            oz8 oz8Var = this.c;
                            long max = !oz8Var.y ? oz8Var.s : Math.max(oz8Var.E.j(true), oz8Var.s);
                            int a = i18Var.a();
                            v5c v5cVar = oz8Var.x;
                            v5cVar.getClass();
                            v5cVar.e(a, i18Var);
                            v5cVar.a(max, 1, a, 0, null);
                            oz8Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = t73Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
