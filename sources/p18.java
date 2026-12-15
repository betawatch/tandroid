// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p18 implements cnc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ cyb f;
    public final /* synthetic */ cnc g;
    public final /* synthetic */ m41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ j49 k;
    public final /* synthetic */ o1b l;

    public /* synthetic */ p18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, cyb cybVar, cnc cncVar, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, o1b o1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = cybVar;
        this.g = cncVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = j49Var;
        this.l = o1bVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        o1b o1bVar = this.l;
        y18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, o1bVar);
    }
}
