// default package

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lb3 implements o84 {
    public final i73 b;
    public final long c;
    public long d;
    public int f;
    public int h;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[TLObject.FLAG_12];

    static {
        ku6.a("media3.extractor");
    }

    public lb3(i73 i73Var, long j, long j2) {
        this.b = i73Var;
        this.d = j;
        this.c = j2;
    }

    public final boolean a(int i, boolean z) {
        f(i);
        int i2 = this.h - this.f;
        while (i2 < i) {
            lb3 lb3Var = this;
            int i3 = i;
            boolean z2 = z;
            i2 = lb3Var.j(this.e, this.f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            lb3Var.h = lb3Var.f + i2;
            this = lb3Var;
            i = i3;
            z = z2;
        }
        this.f += i;
        return true;
    }

    @Override // o84
    public final void b(int i, int i2, byte[] bArr) {
        d(bArr, i, i2, false);
    }

    @Override // o84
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
            i4 = j(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.d += i4;
        }
        return i4 != -1;
    }

    @Override // o84
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // o84
    public final long e() {
        return this.d + this.f;
    }

    public final void f(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, xec.i(bArr.length << 1, 65536 + i2, i2 + TLObject.FLAG_19));
        }
    }

    @Override // o84
    public final void g(int i) {
        a(i, false);
    }

    @Override // o84
    public final long getLength() {
        return this.c;
    }

    @Override // o84
    public final long getPosition() {
        return this.d;
    }

    @Override // o84
    public final void h() {
        this.f = 0;
    }

    public final int i(int i, int i2, byte[] bArr) {
        lb3 lb3Var;
        int min;
        f(i2);
        int i3 = this.h;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            lb3Var = this;
            min = lb3Var.j(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            lb3Var.h += min;
        } else {
            lb3Var = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(lb3Var.e, lb3Var.f, bArr, i, min);
        lb3Var.f += min;
        return min;
    }

    public final int j(byte[] bArr, int i, int i2, int i3, boolean z) {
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

    @Override // o84
    public final void k(int i) {
        m(i, false);
    }

    public final int l(int i) {
        lb3 lb3Var;
        int min = Math.min(this.h, i);
        n(min);
        if (min == 0) {
            byte[] bArr = this.a;
            lb3Var = this;
            min = lb3Var.j(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            lb3Var = this;
        }
        if (min != -1) {
            lb3Var.d += min;
        }
        return min;
    }

    public final boolean m(int i, boolean z) {
        int min = Math.min(this.h, i);
        n(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.a;
            i2 = j(bArr, -i2, Math.min(i, bArr.length + i2), i2, z);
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

    @Override // i73
    public final int read(byte[] bArr, int i, int i2) {
        lb3 lb3Var;
        int i3 = this.h;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, min);
            n(min);
            i4 = min;
        }
        if (i4 == 0) {
            lb3Var = this;
            i4 = lb3Var.j(bArr, i, i2, 0, true);
        } else {
            lb3Var = this;
        }
        if (i4 != -1) {
            lb3Var.d += i4;
        }
        return i4;
    }

    @Override // o84
    public final void readFully(byte[] bArr, int i, int i2) {
        c(bArr, i, i2, false);
    }
}
