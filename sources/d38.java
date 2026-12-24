// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d38 implements cqc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ k0c f;
    public final /* synthetic */ cqc g;
    public final /* synthetic */ j41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ j69 k;
    public final /* synthetic */ f3b l;

    public /* synthetic */ d38(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, k0c k0cVar, cqc cqcVar, j41 j41Var, Runnable runnable, Runnable runnable2, j69 j69Var, f3b f3bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = k0cVar;
        this.g = cqcVar;
        this.h = j41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = j69Var;
        this.l = f3bVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        f3b f3bVar = this.l;
        l38.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, f3bVar);
    }
}
