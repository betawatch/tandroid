// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class kr7 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ at7 a;
    public final /* synthetic */ twd b;
    public final /* synthetic */ uwd c;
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

    public /* synthetic */ kr7(at7 at7Var, twd twdVar, uwd uwdVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = at7Var;
        this.b = twdVar;
        this.c = uwdVar;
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
        at7 at7Var = this.a;
        twd twdVar = this.b;
        uwd uwdVar = this.c;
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
        uwd.a(twdVar);
        twd d = uwd.d(uwdVar, "MessagesStorage.getMessages");
        cs7 g0 = at7Var.g0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, uwdVar);
        uwd.a(d);
        Utilities.d.b(new vq7(uwd.d(uwdVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), g0, (byte) 7));
    }
}
