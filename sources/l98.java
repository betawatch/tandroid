// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l98 implements qhe {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ krd f;
    public final /* synthetic */ qhe g;
    public final /* synthetic */ x51 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ d99 k;
    public final /* synthetic */ uab l;

    public /* synthetic */ l98(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, krd krdVar, qhe qheVar, x51 x51Var, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = krdVar;
        this.g = qheVar;
        this.h = x51Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = d99Var;
        this.l = uabVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        uab uabVar = this.l;
        u98.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, uabVar);
    }
}
