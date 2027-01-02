// default package

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ab3 implements f84 {
    public final h63 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[TLObject.FLAG_12];

    static {
        qu6.a("media3.extractor");
    }

    public ab3(h63 h63Var, long j, long j2) {
        this.b = h63Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        c(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            ab3 ab3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = ab3Var.e(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            ab3Var.h = ab3Var.f + i2;
            this = ab3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // f84
    public final void b(int i, int i2, byte[] bArr) {
        j(bArr, i, i2, false);
    }

    public final void c(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, ojf.j(bArr.length << 1, 65536 + i2, i2 + TLObject.FLAG_19));
        }
    }

    public final int d(int i, int i2, byte[] bArr) {
        ab3 ab3Var;
        int min;
        c(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            ab3Var = this;
            min = ab3Var.e(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            ab3Var.h += min;
        } else {
            ab3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(ab3Var.e, ab3Var.f, bArr, i, min);
        ab3Var.f += min;
        return min;
    }

    public final int e(byte[] bArr, int i, int i2, int i3, boolean z) {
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

    @Override // f84
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.h;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            i(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = e(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        return i4 != -1;
    }

    public final int g(int i) {
        ab3 ab3Var;
        int min = Math.min(this.h, i);
        i(min);
        if (min == 0) {
            byte[] bArr = this.a;
            ab3Var = this;
            min = ab3Var.e(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            ab3Var = this;
        }
        if (min != -1) {
            ab3Var.d += min;
        }
        return min;
    }

    @Override // f84
    public final long getLength() {
        return this.c;
    }

    @Override // f84
    public final long getPosition() {
        return this.d;
    }

    public final boolean h(int i, boolean z) {
        int min = Math.min(this.h, i);
        i(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = e(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
        }
        if (i2 != -1) {
            this.d += i2;
        }
        return i2 != -1;
    }

    public final void i(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - TLObject.FLAG_19 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // f84
    public final boolean j(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // f84
    public final long k() {
        return this.d + this.f;
    }

    @Override // f84
    public final void q(int i) {
        a(i, false);
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        ab3 ab3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            i(min);
            i4 = min;
        }
        if (i4 == 0) {
            ab3Var = this;
            i4 = ab3Var.e(bArr, i, i2, 0, true);
        } else {
            ab3Var = this;
        }
        if (i4 != -1) {
            ab3Var.d += i4;
        }
        return i4;
    }

    @Override // f84
    public final void readFully(byte[] bArr, int i, int i2) {
        f(bArr, i, i2, false);
    }

    @Override // f84
    public final void u() {
        this.f = 0;
    }

    @Override // f84
    public final void v(int i) {
        h(i, false);
    }
}
