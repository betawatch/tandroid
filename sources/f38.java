// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f38 implements Runnable {
    public final /* synthetic */ m1b H;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ule e;
    public final /* synthetic */ ubf f;
    public final /* synthetic */ v41 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ TLRPC.TL_textWithEntities r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ Runnable x;
    public final /* synthetic */ um9 y;

    public /* synthetic */ f38(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ule uleVar, ubf ubfVar, v41 v41Var, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = uleVar;
        this.f = ubfVar;
        this.h = v41Var;
        this.n = j2;
        this.r = tL_textWithEntities;
        this.s = z;
        this.w = runnable;
        this.x = runnable2;
        this.y = um9Var;
        this.H = m1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        int i = this.b;
        long j = this.n;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.r;
        boolean z = this.s;
        ule uleVar = this.e;
        ubf ubfVar = this.f;
        v41 v41Var = this.h;
        n38 n38Var = new n38(context, i, j, tL_textWithEntities, z, uleVar, ubfVar, v41Var, this.w, this.x, this.y, this.H);
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        Boolean valueOf = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
        ubfVar.a(Boolean.TRUE);
        m9e m9eVar = new m9e();
        m9eVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i).sendRequest(m9eVar, new e95(ubfVar, i, context, uleVar, v41Var, valueOf, this.d, n38Var));
    }
}
