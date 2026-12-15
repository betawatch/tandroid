// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements Runnable {
    public final /* synthetic */ l1b E;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yxb e;
    public final /* synthetic */ xmc f;
    public final /* synthetic */ m41 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ i49 y;

    public /* synthetic */ f18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, yxb yxbVar, xmc xmcVar, m41 m41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = yxbVar;
        this.f = xmcVar;
        this.h = m41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = i49Var;
        this.E = l1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        yxb yxbVar = this.e;
        xmc xmcVar = this.f;
        m41 m41Var = this.h;
        m18 m18Var = new m18(context, i, j, tL_textWithEntities, z, yxbVar, xmcVar, m41Var, this.w, this.x, this.y, this.E);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        xmcVar.a(Boolean.TRUE);
        TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
        getuniquestargift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(getuniquestargift, new l75(xmcVar, i, context, yxbVar, m41Var, valueOf, this.d, m18Var));
    }
}
