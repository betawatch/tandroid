// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements ubf {
    public final /* synthetic */ ze a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qfd e;
    public final /* synthetic */ ule f;
    public final /* synthetic */ sv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ ut0(ze zeVar, Context context, int i, long j, qfd qfdVar, ule uleVar, sv0 sv0Var, p pVar) {
        this.a = zeVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = qfdVar;
        this.f = uleVar;
        this.g = sv0Var;
        this.h = pVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        this.a.dismiss();
        new du0(this.b, this.c, this.d, this.e, null, (d5d) obj, this.f, this.g, this.h).show();
    }
}
