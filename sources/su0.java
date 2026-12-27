// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su0 implements ege {
    public final /* synthetic */ df a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ hlc e;
    public final /* synthetic */ bqd f;
    public final /* synthetic */ sw0 g;
    public final /* synthetic */ o h;

    public /* synthetic */ su0(df dfVar, Context context, int i, long j, hlc hlcVar, bqd bqdVar, sw0 sw0Var, o oVar) {
        this.a = dfVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = hlcVar;
        this.f = bqdVar;
        this.g = sw0Var;
        this.h = oVar;
    }

    @Override // ege
    public final void a(Object obj) {
        this.a.dismiss();
        new dv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
