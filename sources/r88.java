// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r88 implements vwc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ z6c g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ b61 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ r88(cxc cxcVar, long j, long j2, Context context, int i, z6c z6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, b61 b61Var, Runnable runnable, Runnable runnable2, s69 s69Var, cab cabVar) {
        this.b = cxcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = z6cVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = b61Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = s69Var;
        this.p = cabVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                a88 a88Var = (a88) obj5;
                jab jabVar = (jab) obj4;
                kab kabVar = (kab) runnable;
                lab labVar = (lab) obj3;
                se5 se5Var = (se5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cxc cxcVar = this.b;
                if (se5Var != null && se5Var.b == j) {
                    cxcVar.a(se5Var);
                    break;
                } else {
                    cxcVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    z6c z6cVar = this.g;
                    if (se5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        b98.y(context, i, z6cVar, a88Var.j(), tL_error, this.i);
                        break;
                    } else {
                        a88Var.dismiss();
                        String M0 = uo6.M0(2131749287, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        b98.x(tL_starGiftUnique, M0, null);
                        b98.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, z6cVar, jabVar, this.l, kabVar, labVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                s69 s69Var = (s69) runnable;
                cab cabVar = (cab) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                cxc cxcVar2 = this.b;
                cxcVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                z6c z6cVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    p88 p88Var = new p88(context2, i2, this.h, this.i, this.j, this.k, z6cVar2, cxcVar2, this.l, runnable2, runnable3, s69Var, cabVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, context2);
                    String M02 = uo6.M0(2131749165, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M02;
                    efVar.X = cn.W2(uo6.a0(null, null, 2131749166, uo6.a0(null, null, 2131749483, c.u(longValue2, false))));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(uo6.M0(2131746309, null), new ow0(longValue2, cxcVar2, i2, j2, p88Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    a88.U0(context2, i2, z6cVar2, j2, 2131749475);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r88(long j, cxc cxcVar, a88 a88Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, z6c z6cVar, jab jabVar, b61 b61Var, kab kabVar, lab labVar, long j3) {
        this.c = j;
        this.b = cxcVar;
        this.m = a88Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = z6cVar;
        this.n = jabVar;
        this.l = b61Var;
        this.o = kabVar;
        this.p = labVar;
        this.i = j3;
    }
}
