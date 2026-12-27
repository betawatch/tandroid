// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d98 implements Runnable {
    public final /* synthetic */ uab H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ krd e;
    public final /* synthetic */ qhe f;
    public final /* synthetic */ x51 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ d99 y;

    public /* synthetic */ d98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, krd krdVar, qhe qheVar, x51 x51Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = krdVar;
        this.f = qheVar;
        this.h = x51Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = d99Var;
        this.H = uabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        krd krdVar = this.e;
        qhe qheVar = this.f;
        x51 x51Var = this.h;
        l98 l98Var = new l98(context, i, j, tL_textWithEntities, z, krdVar, qheVar, x51Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        qheVar.a(Boolean.TRUE);
        red redVar = new red();
        redVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(redVar, new gd5(qheVar, i, context, krdVar, x51Var, valueOf, this.d, l98Var));
    }
}
