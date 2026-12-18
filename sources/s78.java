// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class s78 implements rvc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;
    public final /* synthetic */ f6c g;
    public final /* synthetic */ TL_stars.TL_starGiftUnique h;
    public final /* synthetic */ long i;
    public final /* synthetic */ TLRPC.TL_textWithEntities j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ d51 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Runnable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ s78(yvc yvcVar, long j, long j2, Context context, int i, f6c f6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d51 d51Var, Runnable runnable, Runnable runnable2, bb9 bb9Var, h9b h9bVar) {
        this.b = yvcVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = f6cVar;
        this.h = tL_starGiftUnique;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = d51Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = bb9Var;
        this.p = h9bVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                i78 i78Var = (i78) obj5;
                i9b i9bVar = (i9b) obj4;
                j9b j9bVar = (j9b) runnable;
                k9b k9bVar = (k9b) obj3;
                nd5 nd5Var = (nd5) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yvc yvcVar = this.b;
                if (nd5Var != null && nd5Var.b == j) {
                    yvcVar.a(nd5Var);
                    break;
                } else {
                    yvcVar.a(null);
                    Context context = this.e;
                    int i = this.f;
                    f6c f6cVar = this.g;
                    if (nd5Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                        j88.y(context, i, f6cVar, i78Var.j(), tL_error, this.i);
                        break;
                    } else {
                        i78Var.dismiss();
                        String M0 = on6.M0(2131749330, null);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.h;
                        j88.x(tL_starGiftUnique, M0, null);
                        j88.e(context, i, tL_starGiftUnique, this.d, this.j, this.k, f6cVar, i9bVar, this.l, j9bVar, k9bVar);
                        break;
                    }
                }
                break;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                bb9 bb9Var = (bb9) runnable;
                h9b h9bVar = (h9b) obj3;
                Long l = (Long) obj;
                Boolean bool = Boolean.FALSE;
                yvc yvcVar2 = this.b;
                yvcVar2.a(bool);
                long longValue = l.longValue();
                long j2 = this.d;
                Context context2 = this.e;
                int i2 = this.f;
                f6c f6cVar2 = this.g;
                if (longValue > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue2 = l.longValue();
                    x78 x78Var = new x78(context2, i2, this.h, this.i, this.j, this.k, f6cVar2, yvcVar2, this.l, runnable2, runnable3, bb9Var, h9bVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context2);
                    String M02 = on6.M0(2131749208, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M02;
                    eeVar.X = cm.V2(on6.a0(null, null, 2131749209, on6.a0(null, null, 2131749526, c.s(longValue2, false))));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131746351, null), new qv0(longValue2, yvcVar2, i2, j2, x78Var));
                    alertDialog$Builder.o();
                    break;
                } else {
                    i78.T0(context2, i2, f6cVar2, j2, 2131749518);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s78(long j, yvc yvcVar, i78 i78Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f6c f6cVar, i9b i9bVar, d51 d51Var, j9b j9bVar, k9b k9bVar, long j3) {
        this.c = j;
        this.b = yvcVar;
        this.m = i78Var;
        this.h = tL_starGiftUnique;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = f6cVar;
        this.n = i9bVar;
        this.l = d51Var;
        this.o = j9bVar;
        this.p = k9bVar;
        this.i = j3;
    }
}
