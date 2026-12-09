// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p08 implements zkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ iwb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ p08(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, iwb iwbVar, String str, tza tzaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = iwbVar;
        this.g = str;
        this.h = tzaVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                tza tzaVar = (tza) runnable;
                f85 f85Var = (f85) obj;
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
                f85Var.h = walletonchaingiftactionchangeprice;
                f85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                iwb iwbVar = this.f;
                f08 f08Var = new f08(context, i, tL_starGiftUnique, iwbVar);
                String M0 = kh6.M0(2131750216, null);
                String m = b18.m(j2);
                String str = this.g;
                f08Var.b1(bm.V2(kh6.a0(null, null, 2131749598, str, m)), M0);
                String M02 = kh6.M0(2131749480, null);
                SpannableStringBuilder n = b18.n(j2);
                urb urbVar = f08Var.U1;
                urbVar.g(M02, n, null, null);
                b18.c(f08Var, j2, b18.h(tL_starGiftUnique), iwbVar);
                urbVar.g(kh6.M0(2131749485, null), b18.k(f85Var.b), null, null);
                f08Var.Y0(kh6.M0(2131750216, null));
                f08Var.l2 = 2131749560;
                f08Var.Z0(f85Var);
                f08Var.X0(new g00((Object) tzaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new bdc((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new q08(context, i, iwbVar, f08Var, bool, (byte) 2));
                f08Var.show();
                break;
            default:
                tza tzaVar2 = (tza) runnable;
                f85 f85Var2 = (f85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                f85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                f85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                iwb iwbVar2 = this.f;
                f08 f08Var2 = new f08(context2, i2, tL_starGiftUnique2, iwbVar2);
                String M03 = kh6.M0(bool2.booleanValue() ? 2131749474 : 2131749461, null);
                int i3 = bool2.booleanValue() ? 2131749473 : 2131749475;
                String m2 = b18.m(j3);
                String str2 = this.g;
                f08Var2.b1(bm.V2(kh6.a0(null, null, i3, str2, m2)), M03);
                String M04 = kh6.M0(2131749480, null);
                SpannableStringBuilder n2 = b18.n(j3);
                urb urbVar2 = f08Var2.U1;
                urbVar2.g(M04, n2, null, null);
                b18.c(f08Var2, j3, b18.h(tL_starGiftUnique2), iwbVar2);
                urbVar2.g(kh6.M0(2131749485, null), b18.k(f85Var2.b), null, null);
                b18.b(f08Var2, tL_starGiftUnique2);
                f08Var2.a1(kh6.M0(bool2.booleanValue() ? 2131749469 : 2131749472, null));
                f08Var2.Y0(kh6.M0(2131749476, null));
                f08Var2.l2 = 2131749560;
                f08Var2.Z0(f85Var2);
                f08Var2.X0(new bf(tzaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new cg7((Object) tL_starGiftUnique2, (Object) bool2, (Object) str2, (byte) 2), new q08(context2, i2, iwbVar2, f08Var2, bool2, (byte) 3));
                f08Var2.show();
                break;
        }
    }

    public /* synthetic */ p08(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, iwb iwbVar, String str, tza tzaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = iwbVar;
        this.g = str;
        this.h = tzaVar;
    }
}
