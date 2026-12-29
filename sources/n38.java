// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n38 implements ubf {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ule f;
    public final /* synthetic */ ubf g;
    public final /* synthetic */ v41 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ um9 k;
    public final /* synthetic */ m1b l;

    public /* synthetic */ n38(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ule uleVar, ubf ubfVar, v41 v41Var, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = uleVar;
        this.g = ubfVar;
        this.h = v41Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = um9Var;
        this.l = m1bVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        m1b m1bVar = this.l;
        v38.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, m1bVar);
    }
}
