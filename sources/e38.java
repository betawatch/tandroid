// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e38 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ule g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ v41 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ e38(ubf ubfVar, long j, long j2, Context context, int i, ule uleVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, v41 v41Var, Runnable runnable, Runnable runnable2, um9 um9Var, m1b m1bVar) {
        this.b = ubfVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = uleVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = v41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = um9Var;
        this.p = m1bVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                u28 u28Var = (u28) obj5;
                u1b u1bVar = (u1b) obj4;
                v1b v1bVar = (v1b) runnable;
                w1b w1bVar = (w1b) obj3;
                na5 na5Var = (na5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ubf ubfVar = this.b;
                if (na5Var != null && na5Var.b == j) {
                    ubfVar.a(na5Var);
                    break;
                } else {
                    ubfVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    ule uleVar = this.g;
                    if (na5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        v38.y(context, i, uleVar, u28Var.i(), tL_error, this.i);
                        break;
                    } else {
                        u28Var.dismiss();
                        String M0 = fj6.M0(2131749287, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        v38.x(tL_starGiftUnique, M0, null);
                        v38.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, uleVar, u1bVar, this.l, v1bVar, w1bVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                um9 um9Var = (um9) runnable;
                m1b m1bVar = (m1b) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                ubf ubfVar2 = this.b;
                ubfVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                ule uleVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    j38 j38Var = new j38(context2, i2, this.h, this.i, this.j, this.k, uleVar2, ubfVar2, this.l, runnable2, runnable3, um9Var, m1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, context2);
                    String M02 = fj6.M0(2131749165, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M02;
                    zeVar.X = nm.X2(fj6.a0(null, null, 2131749166, fj6.a0(null, null, 2131749483, c.u(longValue2, false))));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131746276, null), new kv0(longValue2, ubfVar2, i2, j2, j38Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    u28.U0(context2, i2, uleVar2, j2, 2131749475);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e38(long j, ubf ubfVar, u28 u28Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ule uleVar, u1b u1bVar, v41 v41Var, v1b v1bVar, w1b w1bVar, long j3) {
        this.c = j;
        this.b = ubfVar;
        this.m = u28Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = uleVar;
        this.n = u1bVar;
        this.l = v41Var;
        this.o = v1bVar;
        this.p = w1bVar;
        this.i = j3;
    }
}
