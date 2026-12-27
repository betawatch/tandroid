// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m88 implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ege b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ bqd g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ w51 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ m88(ege egeVar, long j, long j2, Context context, int i, bqd bqdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, w51 w51Var, Runnable runnable, Runnable runnable2, e89 e89Var, v9b v9bVar) {
        this.b = egeVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = bqdVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = w51Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = e89Var;
        this.p = v9bVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                v78 v78Var = (v78) obj5;
                aab aabVar = (aab) obj4;
                bab babVar = (bab) runnable;
                cab cabVar = (cab) obj3;
                oe5 oe5Var = (oe5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ege egeVar = this.b;
                if (oe5Var != null && oe5Var.b == j) {
                    egeVar.a(oe5Var);
                    break;
                } else {
                    egeVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    bqd bqdVar = this.g;
                    if (oe5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        w88.y(context, i, bqdVar, v78Var.j(), tL_error, this.i);
                        break;
                    } else {
                        v78Var.dismiss();
                        String M0 = oo6.M0(2131749287, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        w88.x(tL_starGiftUnique, M0, null);
                        w88.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, bqdVar, aabVar, this.l, babVar, cabVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                e89 e89Var = (e89) runnable;
                v9b v9bVar = (v9b) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                ege egeVar2 = this.b;
                egeVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                bqd bqdVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    k88 k88Var = new k88(context2, i2, this.h, this.i, this.j, this.k, bqdVar2, egeVar2, this.l, runnable2, runnable3, e89Var, v9bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, context2);
                    String M02 = oo6.M0(2131749165, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M02;
                    dfVar.X = an.X2(oo6.a0(null, null, 2131749166, oo6.a0(null, null, 2131749483, c.u(longValue2, false))));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(oo6.M0(2131746309, null), new kw0(longValue2, egeVar2, i2, j2, k88Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    v78.U0(context2, i2, bqdVar2, j2, 2131749475);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m88(long j, ege egeVar, v78 v78Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, bqd bqdVar, aab aabVar, w51 w51Var, bab babVar, cab cabVar, long j3) {
        this.c = j;
        this.b = egeVar;
        this.m = v78Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = bqdVar;
        this.n = aabVar;
        this.l = w51Var;
        this.o = babVar;
        this.p = cabVar;
        this.i = j3;
    }
}
