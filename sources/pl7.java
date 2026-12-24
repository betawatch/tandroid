// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class pl7 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ en7 a;
    public final /* synthetic */ r5c b;
    public final /* synthetic */ s5c c;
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

    public /* synthetic */ pl7(en7 en7Var, r5c r5cVar, s5c s5cVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = en7Var;
        this.b = r5cVar;
        this.c = s5cVar;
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
        en7 en7Var = this.a;
        r5c r5cVar = this.b;
        s5c s5cVar = this.c;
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
        s5c.a(r5cVar);
        r5c d = s5c.d(s5cVar, "MessagesStorage.getMessages");
        hm7 f0 = en7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, s5cVar);
        s5c.a(d);
        Utilities.d.b(new uf7(s5c.d(s5cVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 28));
    }
}
