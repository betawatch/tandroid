// default package

import android.net.Uri;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class o61 extends ah0 {
    public final n61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o61(byte[] bArr) {
        super(false);
        n61 n61Var = new n61(bArr);
        this.a = n61Var;
        g5f.f(bArr.length > 0);
    }

    @Override // o93
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // o93
    public final Uri getUri() {
        return this.b;
    }

    @Override // o93
    public final long open(u93 u93Var) {
        transferInitializing(u93Var);
        Uri uri = u93Var.a;
        long j = u93Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = u93Var.e;
        if (j2 > bArr.length) {
            throw new r93(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(u93Var);
        return j != -1 ? j : this.e;
    }

    @Override // g93
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.e;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.c;
        bArr2.getClass();
        System.arraycopy(bArr2, this.d, bArr, i, min);
        this.d += min;
        this.e -= min;
        bytesTransferred(min);
        return min;
    }
}
