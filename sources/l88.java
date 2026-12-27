// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l88 implements xfe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bqd f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ l88(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, bqd bqdVar, String str, n9b n9bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = bqdVar;
        this.g = str;
        this.h = n9bVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                n9b n9bVar = (n9b) runnable;
                oe5 oe5Var = (oe5) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                il ilVar = il.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(ilVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                oe5Var.h = walletonchaingiftactionchangeprice;
                oe5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                bqd bqdVar = this.f;
                v78 v78Var = new v78(context, i, tL_starGiftUnique, bqdVar);
                String M0 = oo6.M0(2131750142, null);
                String n = w88.n(j2);
                String str = this.g;
                v78Var.c1(an.X2(oo6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = oo6.M0(2131749396, null);
                SpannableStringBuilder o = w88.o(j2);
                nld nldVar = v78Var.X1;
                nldVar.g(M02, o, null, null);
                w88.c(v78Var, j2, w88.h(tL_starGiftUnique), bqdVar);
                nldVar.g(oo6.M0(2131749401, null), w88.l(oe5Var.b), null, null);
                v78Var.Z0(oo6.M0(2131750142, null));
                v78Var.o2 = 2131749476;
                v78Var.a1(oe5Var);
                v78Var.Y0(new k10((Object) n9bVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 9), new n7e((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new j88(context, i, bqdVar, v78Var, bool, (byte) 3));
                v78Var.show();
                break;
            default:
                n9b n9bVar2 = (n9b) runnable;
                oe5 oe5Var2 = (oe5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                oe5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                oe5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                bqd bqdVar2 = this.f;
                v78 v78Var2 = new v78(context2, i2, tL_starGiftUnique2, bqdVar2);
                String M03 = oo6.M0(bool2.booleanValue() ? 2131749390 : 2131749377, null);
                int i3 = bool2.booleanValue() ? 2131749389 : 2131749391;
                String n2 = w88.n(j3);
                String str2 = this.g;
                v78Var2.c1(an.X2(oo6.a0(null, null, i3, str2, n2)), M03);
                String M04 = oo6.M0(2131749396, null);
                SpannableStringBuilder o2 = w88.o(j3);
                nld nldVar2 = v78Var2.X1;
                nldVar2.g(M04, o2, null, null);
                w88.c(v78Var2, j3, w88.h(tL_starGiftUnique2), bqdVar2);
                nldVar2.g(oo6.M0(2131749401, null), w88.l(oe5Var2.b), null, null);
                w88.b(v78Var2, tL_starGiftUnique2);
                v78Var2.b1(oo6.M0(bool2.booleanValue() ? 2131749385 : 2131749388, null));
                v78Var2.Z0(oo6.M0(2131749392, null));
                v78Var2.o2 = 2131749476;
                v78Var2.a1(oe5Var2);
                v78Var2.Y0(new cg(n9bVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 4), new xm7((Object) tL_starGiftUnique2, (Object) bool2, (Object) str2, (byte) 2), new j88(context2, i2, bqdVar2, v78Var2, bool2, (byte) 2));
                v78Var2.show();
                break;
        }
    }

    public /* synthetic */ l88(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, bqd bqdVar, String str, n9b n9bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = bqdVar;
        this.g = str;
        this.h = n9bVar;
    }
}
