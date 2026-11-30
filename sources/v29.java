// default package

import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v29 extends InputStream {
    public int a;
    public int b;
    public final /* synthetic */ x29 c;

    public v29(x29 x29Var, u29 u29Var) {
        this.c = x29Var;
        this.a = x29Var.d(u29Var.b + 4);
        this.b = u29Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            m6d.h("buffer");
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
        x29 x29Var = this.c;
        int d = x29Var.d(i4);
        int i5 = d + i2;
        int i6 = x29Var.b;
        RandomAccessFile randomAccessFile = x29Var.a;
        if (i5 <= i6) {
            randomAccessFile.seek(d);
            randomAccessFile.readFully(bArr, i, i2);
        } else {
            int i7 = i6 - d;
            randomAccessFile.seek(d);
            randomAccessFile.readFully(bArr, i, i7);
            randomAccessFile.seek(16L);
            randomAccessFile.readFully(bArr, i + i7, i2 - i7);
        }
        this.a = x29Var.d(this.a + i2);
        this.b -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        x29 x29Var = this.c;
        RandomAccessFile randomAccessFile = x29Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = x29Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
