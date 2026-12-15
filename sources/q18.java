// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q18 implements zmc {
    public final /* synthetic */ int a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ TLRPC.InputPeer c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ v08 g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ long i;
    public final /* synthetic */ ayb j;
    public final /* synthetic */ o1b k;
    public final /* synthetic */ m41 l;
    public final /* synthetic */ p1b m;
    public final /* synthetic */ q1b n;
    public final /* synthetic */ long o;

    public /* synthetic */ q18(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, v08 v08Var, Context context, long j2, ayb aybVar, o1b o1bVar, m41 m41Var, p1b p1bVar, q1b q1bVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = v08Var;
        this.h = context;
        this.i = j2;
        this.j = aybVar;
        this.k = o1bVar;
        this.l = m41Var;
        this.m = p1bVar;
        this.n = q1bVar;
        this.o = j3;
    }

    @Override // zmc
    public final void a(Object obj) {
        long j = this.f;
        v08 v08Var = this.g;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        Context context = this.h;
        int i = this.a;
        long j2 = this.i;
        TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        boolean z = this.e;
        w18.t(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new f18(j, (zmc) obj, v08Var, tL_starGiftUnique, context, i, j2, tL_textWithEntities, z, this.j, this.k, this.l, this.m, this.n, this.o));
    }
}
