// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements w7f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wie f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ s18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, wie wieVar, String str, lza lzaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = wieVar;
        this.g = str;
        this.h = lzaVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                lza lzaVar = (lza) runnable;
                ma5 ma5Var = (ma5) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                vk vkVar = vk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(vkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                ma5Var.h = walletonchaingiftactionchangeprice;
                ma5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                wie wieVar = this.f;
                c18 c18Var = new c18(context, i, tL_starGiftUnique, wieVar);
                String M0 = ki6.M0(2131750142, null);
                String n = d28.n(j2);
                String str = this.g;
                c18Var.c1(nm.X2(ki6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = ki6.M0(2131749396, null);
                SpannableStringBuilder o = d28.o(j2);
                nee neeVar = c18Var.X1;
                neeVar.g(M02, o, null, null);
                d28.c(c18Var, j2, d28.h(tL_starGiftUnique), wieVar);
                neeVar.g(ki6.M0(2131749401, null), d28.l(ma5Var.b), null, null);
                c18Var.Z0(ki6.M0(2131750142, null));
                c18Var.o2 = 2131749476;
                c18Var.a1(ma5Var);
                c18Var.Y0(new v00((Object) lzaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 9), new wze((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new q18(context, i, wieVar, c18Var, bool, (byte) 3));
                c18Var.show();
                break;
            default:
                lza lzaVar2 = (lza) runnable;
                ma5 ma5Var2 = (ma5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                ma5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                ma5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                wie wieVar2 = this.f;
                c18 c18Var2 = new c18(context2, i2, tL_starGiftUnique2, wieVar2);
                String M03 = ki6.M0(bool2.booleanValue() ? 2131749390 : 2131749377, null);
                int i3 = bool2.booleanValue() ? 2131749389 : 2131749391;
                String n2 = d28.n(j3);
                String str2 = this.g;
                c18Var2.c1(nm.X2(ki6.a0(null, null, i3, str2, n2)), M03);
                String M04 = ki6.M0(2131749396, null);
                SpannableStringBuilder o2 = d28.o(j3);
                nee neeVar2 = c18Var2.X1;
                neeVar2.g(M04, o2, null, null);
                d28.c(c18Var2, j3, d28.h(tL_starGiftUnique2), wieVar2);
                neeVar2.g(ki6.M0(2131749401, null), d28.l(ma5Var2.b), null, null);
                d28.b(c18Var2, tL_starGiftUnique2);
                c18Var2.b1(ki6.M0(bool2.booleanValue() ? 2131749385 : 2131749388, null));
                c18Var2.Z0(ki6.M0(2131749392, null));
                c18Var2.o2 = 2131749476;
                c18Var2.a1(ma5Var2);
                c18Var2.Y0(new tf(lzaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 4), new bg7((Object) tL_starGiftUnique2, (Object) bool2, (Object) str2, (byte) 2), new q18(context2, i2, wieVar2, c18Var2, bool2, (byte) 2));
                c18Var2.show();
                break;
        }
    }

    public /* synthetic */ s18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, wie wieVar, String str, lza lzaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = wieVar;
        this.g = str;
        this.h = lzaVar;
    }
}
