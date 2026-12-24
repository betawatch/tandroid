// default package

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sd3 implements ab4 {
    public final p93 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[TLObject.FLAG_12];

    static {
        q07.a("media3.extractor");
    }

    public sd3(p93 p93Var, long j, long j2) {
        this.b = p93Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        g(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            sd3 sd3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = sd3Var.k(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            sd3Var.h = sd3Var.f + i2;
            this = sd3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // ab4
    public final void b(int i, int i2, byte[] bArr) {
        d(bArr, i, i2, false);
    }

    @Override // ab4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            n(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = k(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        return i4 != -1;
    }

    @Override // ab4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // ab4
    public final long e() {
        return this.d + this.f;
    }

    @Override // ab4
    public final void f(int i) {
        a(i, false);
    }

    public final void g(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, spc.i(bArr.length << 1, 65536 + i2, i2 + TLObject.FLAG_19));
        }
    }

    @Override // ab4
    public final long getLength() {
        return this.c;
    }

    @Override // ab4
    public final long getPosition() {
        return this.d;
    }

    public final int h(int i, int i2, byte[] bArr) {
        sd3 sd3Var;
        int min;
        g(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            sd3Var = this;
            min = sd3Var.k(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            sd3Var.h += min;
        } else {
            sd3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(sd3Var.e, sd3Var.f, bArr, i, min);
        sd3Var.f += min;
        return min;
    }

    @Override // ab4
    public final void i() {
        this.f = 0;
    }

    @Override // ab4
    public final void j(int i) {
        m(i, false);
    }

    public final int k(byte[] bArr, int i, int i2, int i3, boolean z) {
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

    public final int l(int i) {
        sd3 sd3Var;
        int min = Math.min(this.h, i);
        n(min);
        if (min == 0) {
            byte[] bArr = this.a;
            sd3Var = this;
            min = sd3Var.k(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            sd3Var = this;
        }
        if (min != -1) {
            sd3Var.d += min;
        }
        return min;
    }

    public final boolean m(int i, boolean z) {
        int min = Math.min(this.h, i);
        n(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = k(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        return i2 != -1;
    }

    public final void n(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - TLObject.FLAG_19 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // p93
    public final int read(byte[] bArr, int i, int i2) {
        sd3 sd3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            n(min);
            i4 = min;
        }
        if (i4 == 0) {
            sd3Var = this;
            i4 = sd3Var.k(bArr, i, i2, 0, true);
        } else {
            sd3Var = this;
        }
        if (i4 != -1) {
            sd3Var.d += i4;
        }
        return i4;
    }

    @Override // ab4
    public final void readFully(byte[] bArr, int i, int i2) {
        c(bArr, i, i2, false);
    }
}
