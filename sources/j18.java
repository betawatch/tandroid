// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j18 implements qmc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ rxb f;
    public final /* synthetic */ qmc g;
    public final /* synthetic */ m41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ f49 k;
    public final /* synthetic */ i1b l;

    public /* synthetic */ j18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rxb rxbVar, qmc qmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, f49 f49Var, i1b i1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = rxbVar;
        this.g = qmcVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = f49Var;
        this.l = i1bVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        i1b i1bVar = this.l;
        s18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, i1bVar);
    }
}
