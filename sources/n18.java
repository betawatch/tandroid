// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements zmc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ayb f;
    public final /* synthetic */ zmc g;
    public final /* synthetic */ m41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ j49 k;
    public final /* synthetic */ m1b l;

    public /* synthetic */ n18(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ayb aybVar, zmc zmcVar, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = aybVar;
        this.g = zmcVar;
        this.h = m41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = j49Var;
        this.l = m1bVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        m1b m1bVar = this.l;
        w18.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, m1bVar);
    }
}
