// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m18 implements xmc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ yxb f;
    public final /* synthetic */ xmc g;
    public final /* synthetic */ m41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ i49 k;
    public final /* synthetic */ l1b l;

    public /* synthetic */ m18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yxb yxbVar, xmc xmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = yxbVar;
        this.g = xmcVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = i49Var;
        this.l = l1bVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        l1b l1bVar = this.l;
        v18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, l1bVar);
    }
}
