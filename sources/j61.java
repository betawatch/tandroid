// default package

import android.net.Uri;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j61 extends vg0 {
    public final i61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j61(byte[] bArr) {
        super(false);
        i61 i61Var = new i61(bArr);
        this.a = i61Var;
        u4f.f(bArr.length > 0);
    }

    @Override // l93
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // l93
    public final Uri getUri() {
        return this.b;
    }

    @Override // l93
    public final long open(r93 r93Var) {
        transferInitializing(r93Var);
        Uri uri = r93Var.a;
        long j = r93Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = r93Var.e;
        if (j2 > bArr.length) {
            throw new o93(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(r93Var);
        return j != -1 ? j : this.e;
    }

    @Override // d93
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
