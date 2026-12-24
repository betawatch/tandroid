// default package

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class by5 implements mc3 {
    public final mc3 a;
    public final int b;
    public final rd9 c;
    public final byte[] d;
    public int e;

    public by5(mc3 mc3Var, int i, rd9 rd9Var) {
        alf.f(i > 0);
        this.a = mc3Var;
        this.b = i;
        this.c = rd9Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // mc3
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        this.a.addTransferListener(sncVar);
    }

    @Override // mc3
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // mc3
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // mc3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // mc3
    public final long open(sc3 sc3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // ec3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        mc3 mc3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (mc3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & j38.d4) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = mc3Var.read(bArr3, i4, i6);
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
                            ye8 ye8Var = new ye8(i5, bArr3);
                            rd9 rd9Var = this.c;
                            long max = !rd9Var.y ? rd9Var.s : Math.max(rd9Var.H.o(true), rd9Var.s);
                            int a = ye8Var.a();
                            vmc vmcVar = rd9Var.x;
                            vmcVar.getClass();
                            vmcVar.e(a, ye8Var);
                            vmcVar.a(max, 1, a, 0, null);
                            rd9Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = mc3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
