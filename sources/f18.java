// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements smc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ ayb g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ m41 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ f18(zmc zmcVar, long j, long j2, Context context, int i, ayb aybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, Runnable runnable, Runnable runnable2, j49 j49Var, m1b m1bVar) {
        this.b = zmcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = aybVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = m41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = j49Var;
        this.p = m1bVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                v08 v08Var = (v08) obj5;
                o1b o1bVar = (o1b) obj4;
                p1b p1bVar = (p1b) runnable;
                q1b q1bVar = (q1b) obj3;
                x85 x85Var = (x85) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                zmc zmcVar = this.b;
                if (x85Var != null && x85Var.b == j) {
                    zmcVar.a(x85Var);
                    break;
                } else {
                    zmcVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    ayb aybVar = this.g;
                    if (x85Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        w18.y(context, i, aybVar, v08Var.j(), tL_error, this.i);
                        break;
                    } else {
                        v08Var.dismiss();
                        String M0 = ii6.M0(2131749354, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        w18.x(tL_starGiftUnique, M0, null);
                        w18.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, aybVar, o1bVar, this.l, p1bVar, q1bVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                j49 j49Var = (j49) runnable;
                m1b m1bVar = (m1b) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                zmc zmcVar2 = this.b;
                zmcVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                ayb aybVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    k18 k18Var = new k18(context2, i2, this.h, this.i, this.j, this.k, aybVar2, zmcVar2, this.l, runnable2, runnable3, j49Var, m1bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, context2);
                    String M02 = ii6.M0(2131749244, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = bm.V2(ii6.a0(null, null, 2131749245, ii6.a0(null, null, 2131749550, c.s(longValue2, false))));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                    alertDialog$Builder.j(ii6.M0(2131746387, null), new cv0(longValue2, zmcVar2, i2, j2, k18Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    v08.T0(context2, i2, aybVar2, j2, 2131749542);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f18(long j, zmc zmcVar, v08 v08Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ayb aybVar, o1b o1bVar, m41 m41Var, p1b p1bVar, q1b q1bVar, long j3) {
        this.c = j;
        this.b = zmcVar;
        this.m = v08Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = aybVar;
        this.n = o1bVar;
        this.l = m41Var;
        this.o = p1bVar;
        this.p = q1bVar;
        this.i = j3;
    }
}
