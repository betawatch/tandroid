// default package

import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h61 extends jh0 {
    public final g61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h61(byte[] bArr) {
        super(false);
        g61 g61Var = new g61(bArr);
        this.a = g61Var;
        d7i.f(bArr.length > 0);
    }

    @Override // p63
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // p63
    public final Uri getUri() {
        return this.b;
    }

    @Override // p63
    public final long open(v63 v63Var) {
        transferInitializing(v63Var);
        Uri uri = v63Var.a;
        long j = v63Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = v63Var.e;
        if (j2 > bArr.length) {
            throw new s63(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(v63Var);
        return j != -1 ? j : this.e;
    }

    @Override // h63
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
