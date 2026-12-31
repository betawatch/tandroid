// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt0 implements yjf {
    public final /* synthetic */ bf a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ aod e;
    public final /* synthetic */ wue f;
    public final /* synthetic */ hv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ jt0(bf bfVar, Context context, int i, long j, aod aodVar, wue wueVar, hv0 hv0Var, p pVar) {
        this.a = bfVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = aodVar;
        this.f = wueVar;
        this.g = hv0Var;
        this.h = pVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        this.a.dismiss();
        new st0(this.b, this.c, this.d, this.e, null, (tcd) obj, this.f, this.g, this.h).show();
    }
}
