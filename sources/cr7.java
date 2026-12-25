// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cr7 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ qs7 a;
    public final /* synthetic */ fcc b;
    public final /* synthetic */ gcc c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;
    public final /* synthetic */ int w;
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;

    public /* synthetic */ cr7(qs7 qs7Var, fcc fccVar, gcc gccVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = qs7Var;
        this.b = fccVar;
        this.c = gccVar;
        this.d = j;
        this.e = j2;
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        this.s = i5;
        this.w = i6;
        this.x = i7;
        this.y = j3;
        this.H = i8;
        this.I = z;
        this.J = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qs7 qs7Var = this.a;
        fcc fccVar = this.b;
        gcc gccVar = this.c;
        long j = this.d;
        long j2 = this.e;
        int i = this.f;
        int i2 = this.h;
        int i3 = this.n;
        int i4 = this.r;
        int i5 = this.s;
        int i6 = this.w;
        int i7 = this.x;
        long j3 = this.y;
        int i8 = this.H;
        boolean z = this.I;
        boolean z2 = this.J;
        gcc.a(fccVar);
        fcc d = gcc.d(gccVar, "MessagesStorage.getMessages");
        ur7 f0 = qs7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, gccVar);
        gcc.a(d);
        Utilities.d.b(new wq7(gcc.d(gccVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 6));
    }
}
