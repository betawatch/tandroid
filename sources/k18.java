// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k18 implements qmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yxb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ k18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, yxb yxbVar, String str, a1b a1bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = yxbVar;
        this.g = str;
        this.h = a1bVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                a1b a1bVar = (a1b) runnable;
                w85 w85Var = (w85) obj;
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
                w85Var.h = walletonchaingiftactionchangeprice;
                w85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                yxb yxbVar = this.f;
                u08 u08Var = new u08(context, i, tL_starGiftUnique, yxbVar);
                String M0 = hi6.M0(2131750213, null);
                String n = v18.n(j2);
                String str = this.g;
                u08Var.b1(bm.V2(hi6.a0(null, null, 2131749584, str, n)), M0);
                String M02 = hi6.M0(2131749463, null);
                SpannableStringBuilder o = v18.o(j2);
                jtb jtbVar = u08Var.U1;
                jtbVar.g(M02, o, null, null);
                v18.c(u08Var, j2, v18.h(tL_starGiftUnique), yxbVar);
                jtbVar.g(hi6.M0(2131749468, null), v18.l(w85Var.b), null, null);
                u08Var.Y0(hi6.M0(2131750213, null));
                u08Var.l2 = 2131749543;
                u08Var.Z0(w85Var);
                u08Var.X0(new g00((Object) a1bVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 9), new vec((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new i18(context, i, yxbVar, u08Var, bool, (byte) 3));
                u08Var.show();
                break;
            default:
                a1b a1bVar2 = (a1b) runnable;
                w85 w85Var2 = (w85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                w85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                w85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                yxb yxbVar2 = this.f;
                u08 u08Var2 = new u08(context2, i2, tL_starGiftUnique2, yxbVar2);
                String M03 = hi6.M0(bool2.booleanValue() ? 2131749457 : 2131749444, null);
                int i3 = bool2.booleanValue() ? 2131749456 : 2131749458;
                String n2 = v18.n(j3);
                String str2 = this.g;
                u08Var2.b1(bm.V2(hi6.a0(null, null, i3, str2, n2)), M03);
                String M04 = hi6.M0(2131749463, null);
                SpannableStringBuilder o2 = v18.o(j3);
                jtb jtbVar2 = u08Var2.U1;
                jtbVar2.g(M04, o2, null, null);
                v18.c(u08Var2, j3, v18.h(tL_starGiftUnique2), yxbVar2);
                jtbVar2.g(hi6.M0(2131749468, null), v18.l(w85Var2.b), null, null);
                v18.b(u08Var2, tL_starGiftUnique2);
                u08Var2.a1(hi6.M0(bool2.booleanValue() ? 2131749452 : 2131749455, null));
                u08Var2.Y0(hi6.M0(2131749459, null));
                u08Var2.l2 = 2131749543;
                u08Var2.Z0(w85Var2);
                u08Var2.X0(new bf(a1bVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 4), new xt7(tL_starGiftUnique2, bool2, str2, b2), new i18(context2, i2, yxbVar2, u08Var2, bool2, (byte) 2));
                u08Var2.show();
                break;
        }
    }

    public /* synthetic */ k18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, yxb yxbVar, String str, a1b a1bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = yxbVar;
        this.g = str;
        this.h = a1bVar;
    }
}
