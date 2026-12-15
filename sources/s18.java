// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements cnc {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ x08 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ cyb j;
    public final /* synthetic */ q1b k;
    public final /* synthetic */ m41 l;
    public final /* synthetic */ r1b m;
    public final /* synthetic */ s1b n;
    public final /* synthetic */ long o;

    public /* synthetic */ s18(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, x08 x08Var, Context context, long j2, cyb cybVar, q1b q1bVar, m41 m41Var, r1b r1bVar, s1b s1bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = x08Var;
        this.h = context;
        this.i = j2;
        this.j = cybVar;
        this.k = q1bVar;
        this.l = m41Var;
        this.m = r1bVar;
        this.n = s1bVar;
        this.o = j3;
    }

    @Override // cnc
    public final void a(Object obj) {
        long j = this.f;
        x08 x08Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        y18.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new h18(j, (cnc) obj, x08Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
