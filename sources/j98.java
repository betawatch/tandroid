// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j98 implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ krd g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ x51 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ j98(qhe qheVar, long j, long j2, Context context, int i, krd krdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, x51 x51Var, Runnable runnable, Runnable runnable2, d99 d99Var, uab uabVar) {
        this.b = qheVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = krdVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = x51Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = d99Var;
        this.p = uabVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                s88 s88Var = (s88) obj5;
                zab zabVar = (zab) obj4;
                abb abbVar = (abb) runnable;
                bbb bbbVar = (bbb) obj3;
                pe5 pe5Var = (pe5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qhe qheVar = this.b;
                if (pe5Var != null && pe5Var.b == j) {
                    qheVar.a(pe5Var);
                    break;
                } else {
                    qheVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    krd krdVar = this.g;
                    if (pe5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        u98.y(context, i, krdVar, s88Var.j(), tL_error, this.i);
                        break;
                    } else {
                        s88Var.dismiss();
                        String M0 = qo6.M0(2131749287, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        u98.x(tL_starGiftUnique, M0, null);
                        u98.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, krdVar, zabVar, this.l, abbVar, bbbVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                d99 d99Var = (d99) runnable;
                uab uabVar = (uab) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                qhe qheVar2 = this.b;
                qheVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                krd krdVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    h98 h98Var = new h98(context2, i2, this.h, this.i, this.j, this.k, krdVar2, qheVar2, this.l, runnable2, runnable3, d99Var, uabVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, context2);
                    String M02 = qo6.M0(2131749165, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M02;
                    dfVar.X = an.X2(qo6.a0(null, null, 2131749166, qo6.a0(null, null, 2131749483, c.u(longValue2, false))));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(qo6.M0(2131746309, null), new kw0(longValue2, qheVar2, i2, j2, h98Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    s88.U0(context2, i2, krdVar2, j2, 2131749475);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j98(long j, qhe qheVar, s88 s88Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, krd krdVar, zab zabVar, x51 x51Var, abb abbVar, bbb bbbVar, long j3) {
        this.c = j;
        this.b = qheVar;
        this.m = s88Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = krdVar;
        this.n = zabVar;
        this.l = x51Var;
        this.o = abbVar;
        this.p = bbbVar;
        this.i = j3;
    }
}
