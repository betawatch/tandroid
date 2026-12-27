// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g88 implements Runnable {
    public final /* synthetic */ v9b H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ bqd e;
    public final /* synthetic */ ege f;
    public final /* synthetic */ w51 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ e89 y;

    public /* synthetic */ g88(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, bqd bqdVar, ege egeVar, w51 w51Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, e89 e89Var, v9b v9bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = bqdVar;
        this.f = egeVar;
        this.h = w51Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = e89Var;
        this.H = v9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        bqd bqdVar = this.e;
        ege egeVar = this.f;
        w51 w51Var = this.h;
        o88 o88Var = new o88(context, i, j, tL_textWithEntities, z, bqdVar, egeVar, w51Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        egeVar.a(Boolean.TRUE);
        hdd hddVar = new hdd();
        hddVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(hddVar, new fd5(egeVar, i, context, bqdVar, w51Var, valueOf, this.d, o88Var));
    }
}
