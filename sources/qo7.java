// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo7 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;
    public final /* synthetic */ int J;
    public final /* synthetic */ kq7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;

    public /* synthetic */ qo7(kq7 kq7Var, long j, int i, ArrayList arrayList, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, int i8, int i9, int i10, int i11) {
        this.a = kq7Var;
        this.b = j;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = i5;
        this.s = i6;
        this.w = z2;
        this.x = i7;
        this.y = i8;
        this.H = i9;
        this.I = i10;
        this.J = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getNotificationCenter().k(e38.C, Long.valueOf(this.b), Integer.valueOf(this.c), this.d, Boolean.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.h), Integer.valueOf(this.n), Integer.valueOf(this.r), Integer.valueOf(this.s), Boolean.valueOf(this.w), Integer.valueOf(this.x), Integer.valueOf(this.y), Integer.valueOf(this.H), Integer.valueOf(this.I), Integer.valueOf(this.J));
    }
}
