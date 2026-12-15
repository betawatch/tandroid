// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements vmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ cyb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ n18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, cyb cybVar, String str, d1b d1bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = cybVar;
        this.g = str;
        this.h = d1bVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                d1b d1bVar = (d1b) runnable;
                z85 z85Var = (z85) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                jk jkVar = jk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(jkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                z85Var.h = walletonchaingiftactionchangeprice;
                z85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                cyb cybVar = this.f;
                x08 x08Var = new x08(context, i, tL_starGiftUnique, cybVar);
                String M0 = ki6.M0(2131750213, null);
                String n = y18.n(j2);
                String str = this.g;
                x08Var.b1(bm.V2(ki6.a0(null, null, 2131749584, str, n)), M0);
                String M02 = ki6.M0(2131749463, null);
                SpannableStringBuilder o = y18.o(j2);
                ptb ptbVar = x08Var.U1;
                ptbVar.g(M02, o, null, null);
                y18.c(x08Var, j2, y18.h(tL_starGiftUnique), cybVar);
                ptbVar.g(ki6.M0(2131749468, null), y18.l(z85Var.b), null, null);
                x08Var.Y0(ki6.M0(2131750213, null));
                x08Var.l2 = 2131749543;
                x08Var.Z0(z85Var);
                x08Var.X0(new g00((Object) d1bVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 9), new zec((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new l18(context, i, cybVar, x08Var, bool, (byte) 3));
                x08Var.show();
                break;
            default:
                d1b d1bVar2 = (d1b) runnable;
                z85 z85Var2 = (z85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                z85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                z85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                cyb cybVar2 = this.f;
                x08 x08Var2 = new x08(context2, i2, tL_starGiftUnique2, cybVar2);
                String M03 = ki6.M0(bool2.booleanValue() ? 2131749457 : 2131749444, null);
                int i3 = bool2.booleanValue() ? 2131749456 : 2131749458;
                String n2 = y18.n(j3);
                String str2 = this.g;
                x08Var2.b1(bm.V2(ki6.a0(null, null, i3, str2, n2)), M03);
                String M04 = ki6.M0(2131749463, null);
                SpannableStringBuilder o2 = y18.o(j3);
                ptb ptbVar2 = x08Var2.U1;
                ptbVar2.g(M04, o2, null, null);
                y18.c(x08Var2, j3, y18.h(tL_starGiftUnique2), cybVar2);
                ptbVar2.g(ki6.M0(2131749468, null), y18.l(z85Var2.b), null, null);
                y18.b(x08Var2, tL_starGiftUnique2);
                x08Var2.a1(ki6.M0(bool2.booleanValue() ? 2131749452 : 2131749455, null));
                x08Var2.Y0(ki6.M0(2131749459, null));
                x08Var2.l2 = 2131749543;
                x08Var2.Z0(z85Var2);
                x08Var2.X0(new bf(d1bVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 4), new au7(tL_starGiftUnique2, bool2, str2, b2), new l18(context2, i2, cybVar2, x08Var2, bool2, (byte) 2));
                x08Var2.show();
                break;
        }
    }

    public /* synthetic */ n18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, cyb cybVar, String str, d1b d1bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = cybVar;
        this.g = str;
        this.h = d1bVar;
    }
}
