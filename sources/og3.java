// default package

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class og3 implements mf4 {
    public final vb3 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[TLObject.FLAG_12];

    static {
        y57.a("media3.extractor");
    }

    public og3(vb3 vb3Var, long j, long j2) {
        this.b = vb3Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        c(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            og3 og3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = og3Var.g(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            og3Var.h = og3Var.f + i2;
            this = og3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // mf4
    public final void b(int i, int i2, byte[] bArr) {
        e(bArr, i, i2, false);
    }

    public final void c(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, ufe.j(bArr.length << 1, 65536 + i2, i2 + TLObject.FLAG_19));
        }
    }

    @Override // mf4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            k(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = g(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        return i4 != -1;
    }

    @Override // mf4
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    public final int f(int i, int i2, byte[] bArr) {
        og3 og3Var;
        int min;
        c(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            og3Var = this;
            min = og3Var.g(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            og3Var.h += min;
        } else {
            og3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(og3Var.e, og3Var.f, bArr, i, min);
        og3Var.f += min;
        return min;
    }

    public final int g(byte[] bArr, int i, int i2, int i3, boolean z) {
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

    @Override // mf4
    public final long getLength() {
        return this.c;
    }

    @Override // mf4
    public final long getPosition() {
        return this.d;
    }

    @Override // mf4
    public final long h() {
        return this.d + this.f;
    }

    public final int i(int i) {
        og3 og3Var;
        int min = Math.min(this.h, i);
        k(min);
        if (min == 0) {
            byte[] bArr = this.a;
            og3Var = this;
            min = og3Var.g(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            og3Var = this;
        }
        if (min != -1) {
            og3Var.d += min;
        }
        return min;
    }

    public final boolean j(int i, boolean z) {
        int min = Math.min(this.h, i);
        k(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = g(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        return i2 != -1;
    }

    public final void k(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - TLObject.FLAG_19 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // mf4
    public final void m(int i) {
        a(i, false);
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        og3 og3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            k(min);
            i4 = min;
        }
        if (i4 == 0) {
            og3Var = this;
            i4 = og3Var.g(bArr, i, i2, 0, true);
        } else {
            og3Var = this;
        }
        if (i4 != -1) {
            og3Var.d += i4;
        }
        return i4;
    }

    @Override // mf4
    public final void readFully(byte[] bArr, int i, int i2) {
        d(bArr, i, i2, false);
    }

    @Override // mf4
    public final void s() {
        this.f = 0;
    }

    @Override // mf4
    public final void u(int i) {
        j(i, false);
    }
}
