// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e18 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ yxb g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ m41 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ e18(xmc xmcVar, long j, long j2, Context context, int i, yxb yxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, Runnable runnable, Runnable runnable2, i49 i49Var, l1b l1bVar) {
        this.b = xmcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = yxbVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = m41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = i49Var;
        this.p = l1bVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                u08 u08Var = (u08) obj5;
                n1b n1bVar = (n1b) obj4;
                o1b o1bVar = (o1b) runnable;
                p1b p1bVar = (p1b) obj3;
                w85 w85Var = (w85) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                xmc xmcVar = this.b;
                if (w85Var != null && w85Var.b == j) {
                    xmcVar.a(w85Var);
                    break;
                } else {
                    xmcVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    yxb yxbVar = this.g;
                    if (w85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        v18.y(context, i, yxbVar, u08Var.j(), tL_error, this.i);
                        break;
                    } else {
                        u08Var.dismiss();
                        String M0 = hi6.M0(2131749354, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        v18.x(tL_starGiftUnique, M0, null);
                        v18.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, yxbVar, n1bVar, this.l, o1bVar, p1bVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                i49 i49Var = (i49) runnable;
                l1b l1bVar = (l1b) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                xmc xmcVar2 = this.b;
                xmcVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                yxb yxbVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    j18 j18Var = new j18(context2, i2, this.h, this.i, this.j, this.k, yxbVar2, xmcVar2, this.l, runnable2, runnable3, i49Var, l1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar2, context2);
                    String M02 = hi6.M0(2131749244, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(hi6.a0(null, null, 2131749245, hi6.a0(null, null, 2131749550, c.s(longValue2, false))));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(hi6.M0(2131746387, null), new cv0(longValue2, xmcVar2, i2, j2, j18Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    u08.T0(context2, i2, yxbVar2, j2, 2131749542);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e18(long j, xmc xmcVar, u08 u08Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yxb yxbVar, n1b n1bVar, m41 m41Var, o1b o1bVar, p1b p1bVar, long j3) {
        this.c = j;
        this.b = xmcVar;
        this.m = u08Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = yxbVar;
        this.n = n1bVar;
        this.l = m41Var;
        this.o = o1bVar;
        this.p = p1bVar;
        this.i = j3;
    }
}
