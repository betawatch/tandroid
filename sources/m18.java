// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m18 implements qmc {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ r08 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ rxb j;
    public final /* synthetic */ k1b k;
    public final /* synthetic */ m41 l;
    public final /* synthetic */ l1b m;
    public final /* synthetic */ m1b n;
    public final /* synthetic */ long o;

    public /* synthetic */ m18(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, r08 r08Var, Context context, long j2, rxb rxbVar, k1b k1bVar, m41 m41Var, l1b l1bVar, m1b m1bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = r08Var;
        this.h = context;
        this.i = j2;
        this.j = rxbVar;
        this.k = k1bVar;
        this.l = m41Var;
        this.m = l1bVar;
        this.n = m1bVar;
        this.o = j3;
    }

    @Override // qmc
    public final void a(Object obj) {
        long j = this.f;
        r08 r08Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        s18.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new b18(j, (qmc) obj, r08Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
