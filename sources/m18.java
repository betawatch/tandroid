// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m18 implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ wie g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ u41 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ m18(d8f d8fVar, long j, long j2, Context context, int i, wie wieVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, u41 u41Var, Runnable runnable, Runnable runnable2, qy8 qy8Var, sza szaVar) {
        this.b = d8fVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = wieVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = u41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = qy8Var;
        this.p = szaVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                c18 c18Var = (c18) obj5;
                yza yzaVar = (yza) obj4;
                zza zzaVar = (zza) runnable;
                a0b a0bVar = (a0b) obj3;
                ma5 ma5Var = (ma5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                d8f d8fVar = this.b;
                if (ma5Var != null && ma5Var.b == j) {
                    d8fVar.a(ma5Var);
                    break;
                } else {
                    d8fVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    wie wieVar = this.g;
                    if (ma5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        d28.y(context, i, wieVar, c18Var.i(), tL_error, this.i);
                        break;
                    } else {
                        c18Var.dismiss();
                        String M0 = ki6.M0(2131749287, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        d28.x(tL_starGiftUnique, M0, null);
                        d28.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, wieVar, yzaVar, this.l, zzaVar, a0bVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                qy8 qy8Var = (qy8) runnable;
                sza szaVar = (sza) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                d8f d8fVar2 = this.b;
                d8fVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                wie wieVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    r18 r18Var = new r18(context2, i2, this.h, this.i, this.j, this.k, wieVar2, d8fVar2, this.l, runnable2, runnable3, qy8Var, szaVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, context2);
                    String M02 = ki6.M0(2131749165, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M02;
                    zeVar.X = nm.X2(ki6.a0(null, null, 2131749166, ki6.a0(null, null, 2131749483, c.u(longValue2, false))));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131746309, null), new kv0(longValue2, d8fVar2, i2, j2, r18Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    c18.U0(context2, i2, wieVar2, j2, 2131749475);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m18(long j, d8f d8fVar, c18 c18Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wie wieVar, yza yzaVar, u41 u41Var, zza zzaVar, a0b a0bVar, long j3) {
        this.c = j;
        this.b = d8fVar;
        this.m = c18Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = wieVar;
        this.n = yzaVar;
        this.l = u41Var;
        this.o = zzaVar;
        this.p = a0bVar;
        this.i = j3;
    }
}
