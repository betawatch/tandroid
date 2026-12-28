// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v18 implements d8f {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ wie f;
    public final /* synthetic */ d8f g;
    public final /* synthetic */ u41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ qy8 k;
    public final /* synthetic */ sza l;

    public /* synthetic */ v18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wie wieVar, d8f d8fVar, u41 u41Var, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = wieVar;
        this.g = d8fVar;
        this.h = u41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = qy8Var;
        this.l = szaVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        sza szaVar = this.l;
        d28.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, szaVar);
    }
}
