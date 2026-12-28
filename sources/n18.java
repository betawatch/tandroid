// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements Runnable {
    public final /* synthetic */ sza H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ wie e;
    public final /* synthetic */ d8f f;
    public final /* synthetic */ u41 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ qy8 y;

    public /* synthetic */ n18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wie wieVar, d8f d8fVar, u41 u41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = wieVar;
        this.f = d8fVar;
        this.h = u41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = qy8Var;
        this.H = szaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        wie wieVar = this.e;
        d8f d8fVar = this.f;
        u41 u41Var = this.h;
        v18 v18Var = new v18(context, i, j, tL_textWithEntities, z, wieVar, d8fVar, u41Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        d8fVar.a(Boolean.TRUE);
        p6e p6eVar = new p6e();
        p6eVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(p6eVar, new d95(d8fVar, i, context, wieVar, u41Var, valueOf, this.d, v18Var));
    }
}
