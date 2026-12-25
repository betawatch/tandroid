// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getUniqueStarGift;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l88 implements Runnable {
    public final /* synthetic */ cab H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ z6c e;
    public final /* synthetic */ cxc f;
    public final /* synthetic */ b61 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ s69 y;

    public /* synthetic */ l88(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, z6c z6cVar, cxc cxcVar, b61 b61Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, s69 s69Var, cab cabVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = z6cVar;
        this.f = cxcVar;
        this.h = b61Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = s69Var;
        this.H = cabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        z6c z6cVar = this.e;
        cxc cxcVar = this.f;
        b61 b61Var = this.h;
        t88 t88Var = new t88(context, i, j, tL_textWithEntities, z, z6cVar, cxcVar, b61Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        cxcVar.a(Boolean.TRUE);
        TLMethod_payments_getUniqueStarGift tLMethod_payments_getUniqueStarGift = new TLMethod_payments_getUniqueStarGift();
        tLMethod_payments_getUniqueStarGift.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getUniqueStarGift, new jd5(cxcVar, i, context, z6cVar, b61Var, valueOf, this.d, t88Var));
    }
}
