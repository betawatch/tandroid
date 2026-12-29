// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j38 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_textWithEntities e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ule h;
    public final /* synthetic */ ubf n;
    public final /* synthetic */ v41 r;
    public final /* synthetic */ Runnable s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ um9 x;
    public final /* synthetic */ m1b y;

    public /* synthetic */ j38(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ule uleVar, ubf ubfVar, v41 v41Var, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = uleVar;
        this.n = ubfVar;
        this.r = v41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = um9Var;
        this.y = m1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v38.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
