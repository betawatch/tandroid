// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg7 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ nh7 a;
    public final /* synthetic */ rvb b;
    public final /* synthetic */ svb c;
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

    public /* synthetic */ hg7(nh7 nh7Var, rvb rvbVar, svb svbVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = nh7Var;
        this.b = rvbVar;
        this.c = svbVar;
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
        nh7 nh7Var = this.a;
        rvb rvbVar = this.b;
        svb svbVar = this.c;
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
        svb.a(rvbVar);
        rvb d = svb.d(svbVar, "MessagesStorage.getMessages");
        qg7 f0 = nh7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, svbVar);
        svb.a(d);
        Utilities.d.c(new sa7(svb.d(svbVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 20));
    }
}
