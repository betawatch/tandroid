// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dr5 implements q93 {
    public final q93 a;
    public final int b;
    public final k49 c;
    public final byte[] d;
    public int e;

    public dr5(q93 q93Var, int i, k49 k49Var) {
        p5f.f(i > 0);
        this.a = q93Var;
        this.b = i;
        this.c = k49Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // q93
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        this.a.addTransferListener(hbcVar);
    }

    @Override // q93
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // q93
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // q93
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // q93
    public final long open(w93 w93Var) {
        throw new UnsupportedOperationException();
    }

    @Override // i93
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        q93 q93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (q93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & dv7.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = q93Var.read(bArr3, i4, i6);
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
                            z58 z58Var = new z58(i5, bArr3);
                            k49 k49Var = this.c;
                            long max = !k49Var.y ? k49Var.s : Math.max(k49Var.E.n(true), k49Var.s);
                            int a = z58Var.a();
                            jac jacVar = k49Var.x;
                            jacVar.getClass();
                            jacVar.e(a, z58Var);
                            jacVar.a(max, 1, a, 0, null);
                            k49Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = q93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
