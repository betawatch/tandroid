// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz7 implements yjc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ hvb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ dz7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, hvb hvbVar, String str, pya pyaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = hvbVar;
        this.g = str;
        this.h = pyaVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                pya pyaVar = (pya) runnable;
                t65 t65Var = (t65) obj;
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
                t65Var.h = walletonchaingiftactionchangeprice;
                t65Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                hvb hvbVar = this.f;
                ty7 ty7Var = new ty7(context, i, tL_starGiftUnique, hvbVar);
                String M0 = ag6.M0(2131750215, null);
                String m = pz7.m(j2);
                String str = this.g;
                ty7Var.b1(pl.U2(ag6.a0(null, null, 2131749606, str, m)), M0);
                String M02 = ag6.M0(2131749488, null);
                SpannableStringBuilder n = pz7.n(j2);
                rqb rqbVar = ty7Var.U1;
                rqbVar.g(M02, n, null, null);
                pz7.c(ty7Var, j2, pz7.h(tL_starGiftUnique), hvbVar);
                rqbVar.g(ag6.M0(2131749493, null), pz7.k(t65Var.b), null, null);
                ty7Var.Y0(ag6.M0(2131750215, null));
                ty7Var.l2 = 2131749568;
                ty7Var.Z0(t65Var);
                ty7Var.X0(new vz((Object) pyaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new bcc((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new ez7(context, i, hvbVar, ty7Var, bool, (byte) 2));
                ty7Var.show();
                break;
            default:
                pya pyaVar2 = (pya) runnable;
                t65 t65Var2 = (t65) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                t65Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                t65Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                hvb hvbVar2 = this.f;
                ty7 ty7Var2 = new ty7(context2, i2, tL_starGiftUnique2, hvbVar2);
                String M03 = ag6.M0(bool2.booleanValue() ? 2131749482 : 2131749469, null);
                int i3 = bool2.booleanValue() ? 2131749481 : 2131749483;
                String m2 = pz7.m(j3);
                String str2 = this.g;
                ty7Var2.b1(pl.U2(ag6.a0(null, null, i3, str2, m2)), M03);
                String M04 = ag6.M0(2131749488, null);
                SpannableStringBuilder n2 = pz7.n(j3);
                rqb rqbVar2 = ty7Var2.U1;
                rqbVar2.g(M04, n2, null, null);
                pz7.c(ty7Var2, j3, pz7.h(tL_starGiftUnique2), hvbVar2);
                rqbVar2.g(ag6.M0(2131749493, null), pz7.k(t65Var2.b), null, null);
                pz7.b(ty7Var2, tL_starGiftUnique2);
                ty7Var2.a1(ag6.M0(bool2.booleanValue() ? 2131749477 : 2131749480, null));
                ty7Var2.Y0(ag6.M0(2131749484, null));
                ty7Var2.l2 = 2131749568;
                ty7Var2.Z0(t65Var2);
                ty7Var2.X0(new pe(pyaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new xr7(tL_starGiftUnique2, bool2, str2, b2), new ez7(context2, i2, hvbVar2, ty7Var2, bool2, (byte) 3));
                ty7Var2.show();
                break;
        }
    }

    public /* synthetic */ dz7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, hvb hvbVar, String str, pya pyaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = hvbVar;
        this.g = str;
        this.h = pyaVar;
    }
}
