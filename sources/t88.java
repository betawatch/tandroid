// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t88 implements cxc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ z6c f;
    public final /* synthetic */ cxc g;
    public final /* synthetic */ b61 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ s69 k;
    public final /* synthetic */ cab l;

    public /* synthetic */ t88(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, z6c z6cVar, cxc cxcVar, b61 b61Var, Runnable runnable, Runnable runnable2, s69 s69Var, cab cabVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = z6cVar;
        this.g = cxcVar;
        this.h = b61Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = s69Var;
        this.l = cabVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        cab cabVar = this.l;
        b98.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, cabVar);
    }
}
