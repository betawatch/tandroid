// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TLRPC.TL_textWithEntities e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ h8c h;
    public final /* synthetic */ kyc n;
    public final /* synthetic */ d61 r;
    public final /* synthetic */ Runnable s;
    public final /* synthetic */ Runnable w;
    public final /* synthetic */ h99 x;
    public final /* synthetic */ cbb y;

    public /* synthetic */ m98(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, h8c h8cVar, kyc kycVar, d61 d61Var, Runnable runnable, Runnable runnable2, h99 h99Var, cbb cbbVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = h8cVar;
        this.n = kycVar;
        this.r = d61Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = h99Var;
        this.y = cbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z98.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
