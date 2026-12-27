// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h98 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_textWithEntities e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ krd h;
    public final /* synthetic */ qhe n;
    public final /* synthetic */ x51 r;
    public final /* synthetic */ Runnable s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ d99 x;
    public final /* synthetic */ uab y;

    public /* synthetic */ h98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, krd krdVar, qhe qheVar, x51 x51Var, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = krdVar;
        this.n = qheVar;
        this.r = x51Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = d99Var;
        this.y = uabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u98.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
