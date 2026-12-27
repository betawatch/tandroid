// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su0 implements qhe {
    public final /* synthetic */ df a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ pmc e;
    public final /* synthetic */ krd f;
    public final /* synthetic */ sw0 g;
    public final /* synthetic */ o h;

    public /* synthetic */ su0(df dfVar, Context context, int i, long j, pmc pmcVar, krd krdVar, sw0 sw0Var, o oVar) {
        this.a = dfVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = pmcVar;
        this.f = krdVar;
        this.g = sw0Var;
        this.h = oVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        this.a.dismiss();
        new dv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
