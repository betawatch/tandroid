// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ wl7 a;
    public final /* synthetic */ p2c b;
    public final /* synthetic */ q2c c;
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

    public /* synthetic */ tk7(wl7 wl7Var, p2c p2cVar, q2c q2cVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = wl7Var;
        this.b = p2cVar;
        this.c = q2cVar;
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
        wl7 wl7Var = this.a;
        p2c p2cVar = this.b;
        q2c q2cVar = this.c;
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
        q2c.a(p2cVar);
        p2c d = q2c.d(q2cVar, "MessagesStorage.getMessages");
        zk7 f0 = wl7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, q2cVar);
        q2c.a(d);
        Utilities.d.b(new xe7(q2c.d(q2cVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 25));
    }
}
