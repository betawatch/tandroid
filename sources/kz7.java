// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz7 implements fkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ nvb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ kz7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, nvb nvbVar, String str, yya yyaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = nvbVar;
        this.g = str;
        this.h = yyaVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                yya yyaVar = (yya) runnable;
                z65 z65Var = (z65) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                dk dkVar = dk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(dkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                z65Var.h = walletonchaingiftactionchangeprice;
                z65Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                nvb nvbVar = this.f;
                az7 az7Var = new az7(context, i, tL_starGiftUnique, nvbVar);
                String M0 = fg6.M0(2131750216, null);
                String m = wz7.m(j2);
                String str = this.g;
                az7Var.b1(ul.U2(fg6.a0(null, null, 2131749607, str, m)), M0);
                String M02 = fg6.M0(2131749489, null);
                SpannableStringBuilder n = wz7.n(j2);
                zqb zqbVar = az7Var.U1;
                zqbVar.g(M02, n, null, null);
                wz7.c(az7Var, j2, wz7.h(tL_starGiftUnique), nvbVar);
                zqbVar.g(fg6.M0(2131749494, null), wz7.k(z65Var.b), null, null);
                az7Var.Y0(fg6.M0(2131750216, null));
                az7Var.l2 = 2131749569;
                az7Var.Z0(z65Var);
                az7Var.X0(new a00((Object) yyaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new hcc((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new lz7(context, i, nvbVar, az7Var, bool, (byte) 2));
                az7Var.show();
                break;
            default:
                yya yyaVar2 = (yya) runnable;
                z65 z65Var2 = (z65) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                z65Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                z65Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                nvb nvbVar2 = this.f;
                az7 az7Var2 = new az7(context2, i2, tL_starGiftUnique2, nvbVar2);
                String M03 = fg6.M0(bool2.booleanValue() ? 2131749483 : 2131749470, null);
                int i3 = bool2.booleanValue() ? 2131749482 : 2131749484;
                String m2 = wz7.m(j3);
                String str2 = this.g;
                az7Var2.b1(ul.U2(fg6.a0(null, null, i3, str2, m2)), M03);
                String M04 = fg6.M0(2131749489, null);
                SpannableStringBuilder n2 = wz7.n(j3);
                zqb zqbVar2 = az7Var2.U1;
                zqbVar2.g(M04, n2, null, null);
                wz7.c(az7Var2, j3, wz7.h(tL_starGiftUnique2), nvbVar2);
                zqbVar2.g(fg6.M0(2131749494, null), wz7.k(z65Var2.b), null, null);
                wz7.b(az7Var2, tL_starGiftUnique2);
                az7Var2.a1(fg6.M0(bool2.booleanValue() ? 2131749478 : 2131749481, null));
                az7Var2.Y0(fg6.M0(2131749485, null));
                az7Var2.l2 = 2131749569;
                az7Var2.Z0(z65Var2);
                az7Var2.X0(new ve(yyaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new ds7(tL_starGiftUnique2, bool2, str2, b2), new lz7(context2, i2, nvbVar2, az7Var2, bool2, (byte) 3));
                az7Var2.show();
                break;
        }
    }

    public /* synthetic */ kz7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, nvb nvbVar, String str, yya yyaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = nvbVar;
        this.g = str;
        this.h = yyaVar;
    }
}
