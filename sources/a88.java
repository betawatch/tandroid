// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a88 implements yvc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ f6c f;
    public final /* synthetic */ yvc g;
    public final /* synthetic */ d51 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ bb9 k;
    public final /* synthetic */ h9b l;

    public /* synthetic */ a88(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f6c f6cVar, yvc yvcVar, d51 d51Var, Runnable runnable, Runnable runnable2, bb9 bb9Var, h9b h9bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = f6cVar;
        this.g = yvcVar;
        this.h = d51Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = bb9Var;
        this.l = h9bVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        h9b h9bVar = this.l;
        j88.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, h9bVar);
    }
}
