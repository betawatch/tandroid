// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements xjf {
    public final /* synthetic */ bf a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ fod e;
    public final /* synthetic */ ave f;
    public final /* synthetic */ dv0 g;
    public final /* synthetic */ p h;

    public /* synthetic */ gt0(bf bfVar, Context context, int i, long j, fod fodVar, ave aveVar, dv0 dv0Var, p pVar) {
        this.a = bfVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = fodVar;
        this.f = aveVar;
        this.g = dv0Var;
        this.h = pVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        this.a.dismiss();
        new pt0(this.b, this.c, this.d, this.e, null, (xcd) obj, this.f, this.g, this.h).show();
    }
}
