// default package

import android.net.Uri;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c81 extends ji0 {
    public final b81 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c81(byte[] bArr) {
        super(false);
        b81 b81Var = new b81(bArr);
        this.a = b81Var;
        i4h.f(bArr.length > 0);
    }

    @Override // ec3
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // ec3
    public final Uri getUri() {
        return this.b;
    }

    @Override // ec3
    public final long open(kc3 kc3Var) {
        transferInitializing(kc3Var);
        Uri uri = kc3Var.a;
        long j = kc3Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = kc3Var.e;
        if (j2 > bArr.length) {
            throw new hc3(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(kc3Var);
        return j != -1 ? j : this.e;
    }

    @Override // wb3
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
