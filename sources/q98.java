// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q98 implements kyc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ h8c f;
    public final /* synthetic */ kyc g;
    public final /* synthetic */ d61 h;
    public final /* synthetic */ Runnable i;
    public final /* synthetic */ Runnable j;
    public final /* synthetic */ h99 k;
    public final /* synthetic */ cbb l;

    public /* synthetic */ q98(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h8c h8cVar, kyc kycVar, d61 d61Var, Runnable runnable, Runnable runnable2, h99 h99Var, cbb cbbVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = h8cVar;
        this.g = kycVar;
        this.h = d61Var;
        this.i = runnable;
        this.j = runnable2;
        this.k = h99Var;
        this.l = cbbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        cbb cbbVar = this.l;
        z98.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, cbbVar);
    }
}
