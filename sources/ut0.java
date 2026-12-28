// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements d8f {
    public final /* synthetic */ ze a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ xcd e;
    public final /* synthetic */ wie f;
    public final /* synthetic */ sv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ ut0(ze zeVar, Context context, int i, long j, xcd xcdVar, wie wieVar, sv0 sv0Var, p pVar) {
        this.a = zeVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = xcdVar;
        this.f = wieVar;
        this.g = sv0Var;
        this.h = pVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        this.a.dismiss();
        new du0(this.b, this.c, this.d, this.e, null, (j2d) obj, this.f, this.g, this.h).show();
    }
}
