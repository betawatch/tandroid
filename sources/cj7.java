// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cj7 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ gk7 a;
    public final /* synthetic */ j0c b;
    public final /* synthetic */ k0c c;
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

    public /* synthetic */ cj7(gk7 gk7Var, j0c j0cVar, k0c k0cVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = gk7Var;
        this.b = j0cVar;
        this.c = k0cVar;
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
        this.E = i8;
        this.F = z;
        this.G = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gk7 gk7Var = this.a;
        j0c j0cVar = this.b;
        k0c k0cVar = this.c;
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
        int i8 = this.E;
        boolean z = this.F;
        boolean z2 = this.G;
        k0c.a(j0cVar);
        j0c d = k0c.d(k0cVar, "MessagesStorage.getMessages");
        jj7 f0 = gk7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, k0cVar);
        k0c.a(d);
        Utilities.d.b(new od7(k0c.d(k0cVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 23));
    }
}
