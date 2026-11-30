// default package

import android.net.Uri;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class g51 extends sf0 {
    public final f51 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g51(byte[] bArr) {
        super(false);
        f51 f51Var = new f51(bArr);
        this.a = f51Var;
        yye.f(bArr.length > 0);
    }

    @Override // q73
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // q73
    public final Uri getUri() {
        return this.b;
    }

    @Override // q73
    public final long open(w73 w73Var) {
        transferInitializing(w73Var);
        Uri uri = w73Var.a;
        long j = w73Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = w73Var.e;
        if (j2 > bArr.length) {
            throw new t73(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(w73Var);
        return j != -1 ? j : this.e;
    }

    @Override // i73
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
