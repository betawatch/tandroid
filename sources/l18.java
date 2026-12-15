// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l18 implements smc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ayb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ l18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ayb aybVar, String str, b1b b1bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = aybVar;
        this.g = str;
        this.h = b1bVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                b1b b1bVar = (b1b) runnable;
                x85 x85Var = (x85) obj;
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
                x85Var.h = walletonchaingiftactionchangeprice;
                x85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                ayb aybVar = this.f;
                v08 v08Var = new v08(context, i, tL_starGiftUnique, aybVar);
                String M0 = ii6.M0(2131750213, null);
                String n = w18.n(j2);
                String str = this.g;
                v08Var.b1(bm.V2(ii6.a0(null, null, 2131749584, str, n)), M0);
                String M02 = ii6.M0(2131749463, null);
                SpannableStringBuilder o = w18.o(j2);
                mtb mtbVar = v08Var.U1;
                mtbVar.g(M02, o, null, null);
                w18.c(v08Var, j2, w18.h(tL_starGiftUnique), aybVar);
                mtbVar.g(ii6.M0(2131749468, null), w18.l(x85Var.b), null, null);
                v08Var.Y0(ii6.M0(2131750213, null));
                v08Var.l2 = 2131749543;
                v08Var.Z0(x85Var);
                v08Var.X0(new g00((Object) b1bVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 9), new xec((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new j18(context, i, aybVar, v08Var, bool, (byte) 3));
                v08Var.show();
                break;
            default:
                b1b b1bVar2 = (b1b) runnable;
                x85 x85Var2 = (x85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                x85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                x85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                ayb aybVar2 = this.f;
                v08 v08Var2 = new v08(context2, i2, tL_starGiftUnique2, aybVar2);
                String M03 = ii6.M0(bool2.booleanValue() ? 2131749457 : 2131749444, null);
                int i3 = bool2.booleanValue() ? 2131749456 : 2131749458;
                String n2 = w18.n(j3);
                String str2 = this.g;
                v08Var2.b1(bm.V2(ii6.a0(null, null, i3, str2, n2)), M03);
                String M04 = ii6.M0(2131749463, null);
                SpannableStringBuilder o2 = w18.o(j3);
                mtb mtbVar2 = v08Var2.U1;
                mtbVar2.g(M04, o2, null, null);
                w18.c(v08Var2, j3, w18.h(tL_starGiftUnique2), aybVar2);
                mtbVar2.g(ii6.M0(2131749468, null), w18.l(x85Var2.b), null, null);
                w18.b(v08Var2, tL_starGiftUnique2);
                v08Var2.a1(ii6.M0(bool2.booleanValue() ? 2131749452 : 2131749455, null));
                v08Var2.Y0(ii6.M0(2131749459, null));
                v08Var2.l2 = 2131749543;
                v08Var2.Z0(x85Var2);
                v08Var2.X0(new bf(b1bVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 4), new yt7(tL_starGiftUnique2, bool2, str2, b2), new j18(context2, i2, aybVar2, v08Var2, bool2, (byte) 2));
                v08Var2.show();
                break;
        }
    }

    public /* synthetic */ l18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, ayb aybVar, String str, b1b b1bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = aybVar;
        this.g = str;
        this.h = b1bVar;
    }
}
