// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j18 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_textWithEntities e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ yxb h;
    public final /* synthetic */ xmc n;
    public final /* synthetic */ m41 r;
    public final /* synthetic */ Runnable s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ i49 x;
    public final /* synthetic */ l1b y;

    public /* synthetic */ j18(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yxb yxbVar, xmc xmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = yxbVar;
        this.n = xmcVar;
        this.r = m41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = i49Var;
        this.y = l1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v18.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
