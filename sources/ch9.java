// default package

import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ch9 extends InputStream {
    public int a;
    public int b;
    public final /* synthetic */ eh9 c;

    public ch9(eh9 eh9Var, bh9 bh9Var) {
        this.c = eh9Var;
        this.a = eh9Var.e(bh9Var.b + 4);
        this.b = bh9Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            j9f.i("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.b;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.a;
        eh9 eh9Var = this.c;
        int e = eh9Var.e(i4);
        int i5 = e + i2;
        int i6 = eh9Var.b;
        RandomAccessFile randomAccessFile = eh9Var.a;
        if (i5 <= i6) {
            randomAccessFile.seek(e);
            randomAccessFile.readFully(bArr, i, i2);
        } else {
            int i7 = i6 - e;
            randomAccessFile.seek(e);
            randomAccessFile.readFully(bArr, i, i7);
            randomAccessFile.seek(16L);
            randomAccessFile.readFully(bArr, i + i7, i2 - i7);
        }
        this.a = eh9Var.e(this.a + i2);
        this.b -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        eh9 eh9Var = this.c;
        RandomAccessFile randomAccessFile = eh9Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = eh9Var.e(this.a + 1);
        this.b--;
        return read;
    }
}
