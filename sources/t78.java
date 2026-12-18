// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t78 implements Runnable {
    public final /* synthetic */ h9b H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ f6c e;
    public final /* synthetic */ yvc f;
    public final /* synthetic */ d51 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ bb9 y;

    public /* synthetic */ t78(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, f6c f6cVar, yvc yvcVar, d51 d51Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, bb9 bb9Var, h9b h9bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = f6cVar;
        this.f = yvcVar;
        this.h = d51Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = bb9Var;
        this.H = h9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        f6c f6cVar = this.e;
        yvc yvcVar = this.f;
        d51 d51Var = this.h;
        a88 a88Var = new a88(context, i, j, tL_textWithEntities, z, f6cVar, yvcVar, d51Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        yvcVar.a(Boolean.TRUE);
        TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
        getuniquestargift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(getuniquestargift, new cc5(yvcVar, i, context, f6cVar, d51Var, valueOf, this.d, a88Var));
    }
}
