// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kl7 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ cn7 a;
    public final /* synthetic */ wqe b;
    public final /* synthetic */ xqe c;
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

    public /* synthetic */ kl7(cn7 cn7Var, wqe wqeVar, xqe xqeVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = cn7Var;
        this.b = wqeVar;
        this.c = xqeVar;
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
        cn7 cn7Var = this.a;
        wqe wqeVar = this.b;
        xqe xqeVar = this.c;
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
        xqe.a(wqeVar);
        wqe d = xqe.d(xqeVar, "MessagesStorage.getMessages");
        em7 h0 = cn7Var.h0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, xqeVar);
        xqe.a(d);
        Utilities.d.b(new fk7(xqe.d(xqeVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), h0, (byte) 9));
    }
}
