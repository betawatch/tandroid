// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qo5 implements n83 {
    public final n83 a;
    public final int b;
    public final r09 c;
    public final byte[] d;
    public int e;

    public qo5(n83 n83Var, int i, r09 r09Var) {
        x1f.f(i > 0);
        this.a = n83Var;
        this.b = i;
        this.c = r09Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // n83
    public final void addTransferListener(y7c y7cVar) {
        y7cVar.getClass();
        this.a.addTransferListener(y7cVar);
    }

    @Override // n83
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // n83
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // n83
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // n83
    public final long open(t83 t83Var) {
        throw new UnsupportedOperationException();
    }

    @Override // f83
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        n83 n83Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (n83Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & nr7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = n83Var.read(bArr3, i4, i6);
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
                            m28 m28Var = new m28(i5, bArr3);
                            r09 r09Var = this.c;
                            long max = !r09Var.y ? r09Var.s : Math.max(r09Var.E.m(true), r09Var.s);
                            int a = m28Var.a();
                            a7c a7cVar = r09Var.x;
                            a7cVar.getClass();
                            a7cVar.e(a, m28Var);
                            a7cVar.a(max, 1, a, 0, null);
                            r09Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = n83Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
