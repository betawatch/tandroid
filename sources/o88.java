// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o88 implements ege {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ bqd f;
    public final /* synthetic */ ege g;
    public final /* synthetic */ w51 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ e89 k;
    public final /* synthetic */ v9b l;

    public /* synthetic */ o88(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, bqd bqdVar, ege egeVar, w51 w51Var, Runnable runnable, Runnable runnable2, e89 e89Var, v9b v9bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = bqdVar;
        this.g = egeVar;
        this.h = w51Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = e89Var;
        this.l = v9bVar;
    }

    @Override // ege
    public final void a(Object obj) {
        v9b v9bVar = this.l;
        w88.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, v9bVar);
    }
}
