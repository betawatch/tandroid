// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dh5 {
    public final c7c a;
    public final boolean b;
    public final boolean c;
    public final iv4 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public ch5 m = new ch5();
    public ch5 n = new ch5();
    public boolean k = false;
    public boolean o = false;

    public dh5(c7c c7cVar, boolean z, boolean z2) {
        this.a = c7cVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new iv4(bArr, 0, 0);
        ch5 ch5Var = this.n;
        ch5Var.b = false;
        ch5Var.a = false;
    }
}
