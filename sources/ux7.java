// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux7 implements jic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ stb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ ux7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = stbVar;
        this.g = str;
        this.h = bxaVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                bxa bxaVar = (bxa) runnable;
                l65 l65Var = (l65) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                xj xjVar = xj.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(xjVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                l65Var.h = walletonchaingiftactionchangeprice;
                l65Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                stb stbVar = this.f;
                kx7 kx7Var = new kx7(context, i, tL_starGiftUnique, stbVar);
                String M0 = qf6.M0(2131750215, null);
                String m = gy7.m(j2);
                String str = this.g;
                kx7Var.b1(pl.U2(qf6.a0(null, null, 2131749606, str, m)), M0);
                String M02 = qf6.M0(2131749488, null);
                SpannableStringBuilder n = gy7.n(j2);
                epb epbVar = kx7Var.U1;
                epbVar.g(M02, n, null, null);
                gy7.c(kx7Var, j2, gy7.h(tL_starGiftUnique), stbVar);
                epbVar.g(qf6.M0(2131749493, null), gy7.k(l65Var.b), null, null);
                kx7Var.Y0(qf6.M0(2131750215, null));
                kx7Var.l2 = 2131749568;
                kx7Var.Z0(l65Var);
                kx7Var.X0(new vz((Object) bxaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new oac((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new vx7(context, i, stbVar, kx7Var, bool, (byte) 2));
                kx7Var.show();
                break;
            default:
                bxa bxaVar2 = (bxa) runnable;
                l65 l65Var2 = (l65) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                l65Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                l65Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                stb stbVar2 = this.f;
                kx7 kx7Var2 = new kx7(context2, i2, tL_starGiftUnique2, stbVar2);
                String M03 = qf6.M0(bool2.booleanValue() ? 2131749482 : 2131749469, null);
                int i3 = bool2.booleanValue() ? 2131749481 : 2131749483;
                String m2 = gy7.m(j3);
                String str2 = this.g;
                kx7Var2.b1(pl.U2(qf6.a0(null, null, i3, str2, m2)), M03);
                String M04 = qf6.M0(2131749488, null);
                SpannableStringBuilder n2 = gy7.n(j3);
                epb epbVar2 = kx7Var2.U1;
                epbVar2.g(M04, n2, null, null);
                gy7.c(kx7Var2, j3, gy7.h(tL_starGiftUnique2), stbVar2);
                epbVar2.g(qf6.M0(2131749493, null), gy7.k(l65Var2.b), null, null);
                gy7.b(kx7Var2, tL_starGiftUnique2);
                kx7Var2.a1(qf6.M0(bool2.booleanValue() ? 2131749477 : 2131749480, null));
                kx7Var2.Y0(qf6.M0(2131749484, null));
                kx7Var2.l2 = 2131749568;
                kx7Var2.Z0(l65Var2);
                kx7Var2.X0(new pe(bxaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new cr7(tL_starGiftUnique2, bool2, str2, b2), new vx7(context2, i2, stbVar2, kx7Var2, bool2, (byte) 3));
                kx7Var2.show();
                break;
        }
    }

    public /* synthetic */ ux7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = stbVar;
        this.g = str;
        this.h = bxaVar;
    }
}
