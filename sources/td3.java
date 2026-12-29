// default package

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class td3 implements yb4 {
    public final a93 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[TLObject.FLAG_12];

    static {
        v07.a("media3.extractor");
    }

    public td3(a93 a93Var, long j, long j2) {
        this.b = a93Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        b(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            td3 td3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = td3Var.d(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            td3Var.h = td3Var.f + i2;
            this = td3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    public final void b(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, lbf.j(bArr.length << 1, 65536 + i2, i2 + TLObject.FLAG_19));
        }
    }

    public final int c(int i, int i2, byte[] bArr) {
        td3 td3Var;
        int min;
        b(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            td3Var = this;
            min = td3Var.d(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            td3Var.h += min;
        } else {
            td3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(td3Var.e, td3Var.f, bArr, i, min);
        td3Var.f += min;
        return min;
    }

    public final int d(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.b.read(bArr, i + i3, i2 - i3);
        if (read != -1) {
            return i3 + read;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // yb4
    public final void e(int i, int i2, byte[] bArr) {
        i(bArr, i, i2, false);
    }

    public final int f(int i) {
        td3 td3Var;
        int min = Math.min(this.h, i);
        j(min);
        if (min == 0) {
            byte[] bArr = this.a;
            td3Var = this;
            min = td3Var.d(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            td3Var = this;
        }
        if (min != -1) {
            td3Var.d += min;
        }
        return min;
    }

    @Override // yb4
    public final boolean g(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            j(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = d(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        return i4 != -1;
    }

    @Override // yb4
    public final long getLength() {
        return this.c;
    }

    @Override // yb4
    public final long getPosition() {
        return this.d;
    }

    public final boolean h(int i, boolean z) {
        int min = Math.min(this.h, i);
        j(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = d(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        return i2 != -1;
    }

    @Override // yb4
    public final boolean i(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    public final void j(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - TLObject.FLAG_19 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // yb4
    public final long l() {
        return this.d + this.f;
    }

    @Override // yb4
    public final void m(int i) {
        a(i, false);
    }

    @Override // a93
    public final int read(byte[] bArr, int i, int i2) {
        td3 td3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            j(min);
            i4 = min;
        }
        if (i4 == 0) {
            td3Var = this;
            i4 = td3Var.d(bArr, i, i2, 0, true);
        } else {
            td3Var = this;
        }
        if (i4 != -1) {
            td3Var.d += i4;
        }
        return i4;
    }

    @Override // yb4
    public final void readFully(byte[] bArr, int i, int i2) {
        g(bArr, i, i2, false);
    }

    @Override // yb4
    public final void t() {
        this.f = 0;
    }

    @Override // yb4
    public final void v(int i) {
        h(i, false);
    }
}
