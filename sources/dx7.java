// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx7 implements lhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ysb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ dx7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ysb ysbVar, String str, hwa hwaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = ysbVar;
        this.g = str;
        this.h = hwaVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                hwa hwaVar = (hwa) runnable;
                q55 q55Var = (q55) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                oj ojVar = oj.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(ojVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                q55Var.h = walletonchaingiftactionchangeprice;
                q55Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                ysb ysbVar = this.f;
                tw7 tw7Var = new tw7(context, i, tL_starGiftUnique, ysbVar);
                String M0 = ve6.M0(2131750215, null);
                String l = px7.l(j2);
                String str = this.g;
                tw7Var.b1(gl.T2(ve6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = ve6.M0(2131749488, null);
                SpannableStringBuilder m = px7.m(j2);
                kob kobVar = tw7Var.U1;
                kobVar.g(M02, m, null, null);
                px7.c(tw7Var, j2, px7.g(tL_starGiftUnique), ysbVar);
                kobVar.g(ve6.M0(2131749493, null), px7.j(q55Var.b), null, null);
                tw7Var.Y0(ve6.M0(2131750215, null));
                tw7Var.l2 = 2131749568;
                tw7Var.Z0(q55Var);
                tw7Var.X0(new hz((Object) hwaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new s9c((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new ex7(context, i, ysbVar, tw7Var, bool, (byte) 2));
                tw7Var.show();
                break;
            default:
                hwa hwaVar2 = (hwa) runnable;
                q55 q55Var2 = (q55) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                q55Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                q55Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                ysb ysbVar2 = this.f;
                tw7 tw7Var2 = new tw7(context2, i2, tL_starGiftUnique2, ysbVar2);
                String M03 = ve6.M0(bool2.booleanValue() ? 2131749482 : 2131749469, null);
                int i3 = bool2.booleanValue() ? 2131749481 : 2131749483;
                String l2 = px7.l(j3);
                String str2 = this.g;
                tw7Var2.b1(gl.T2(ve6.a0(null, null, i3, str2, l2)), M03);
                String M04 = ve6.M0(2131749488, null);
                SpannableStringBuilder m2 = px7.m(j3);
                kob kobVar2 = tw7Var2.U1;
                kobVar2.g(M04, m2, null, null);
                px7.c(tw7Var2, j3, px7.g(tL_starGiftUnique2), ysbVar2);
                kobVar2.g(ve6.M0(2131749493, null), px7.j(q55Var2.b), null, null);
                px7.b(tw7Var2, tL_starGiftUnique2);
                tw7Var2.a1(ve6.M0(bool2.booleanValue() ? 2131749477 : 2131749480, null));
                tw7Var2.Y0(ve6.M0(2131749484, null));
                tw7Var2.l2 = 2131749568;
                tw7Var2.Z0(q55Var2);
                tw7Var2.X0(new ge(hwaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new lq7(tL_starGiftUnique2, bool2, str2, b2), new ex7(context2, i2, ysbVar2, tw7Var2, bool2, (byte) 3));
                tw7Var2.show();
                break;
        }
    }

    public /* synthetic */ dx7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, ysb ysbVar, String str, hwa hwaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = ysbVar;
        this.g = str;
        this.h = hwaVar;
    }
}
