// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h18 implements jmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ rxb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ h18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, rxb rxbVar, String str, x0b x0bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = rxbVar;
        this.g = str;
        this.h = x0bVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                x0b x0bVar = (x0b) runnable;
                u85 u85Var = (u85) obj;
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
                u85Var.h = walletonchaingiftactionchangeprice;
                u85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                rxb rxbVar = this.f;
                r08 r08Var = new r08(context, i, tL_starGiftUnique, rxbVar);
                String M0 = fi6.M0(2131750213, null);
                String n = s18.n(j2);
                String str = this.g;
                r08Var.b1(bm.V2(fi6.a0(null, null, 2131749584, str, n)), M0);
                String M02 = fi6.M0(2131749463, null);
                SpannableStringBuilder o = s18.o(j2);
                ctb ctbVar = r08Var.U1;
                ctbVar.g(M02, o, null, null);
                s18.c(r08Var, j2, s18.h(tL_starGiftUnique), rxbVar);
                ctbVar.g(fi6.M0(2131749468, null), s18.l(u85Var.b), null, null);
                r08Var.Y0(fi6.M0(2131750213, null));
                r08Var.l2 = 2131749543;
                r08Var.Z0(u85Var);
                r08Var.X0(new g00((Object) x0bVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 9), new oec((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new f18(context, i, rxbVar, r08Var, bool, (byte) 3));
                r08Var.show();
                break;
            default:
                x0b x0bVar2 = (x0b) runnable;
                u85 u85Var2 = (u85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                u85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                u85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                rxb rxbVar2 = this.f;
                r08 r08Var2 = new r08(context2, i2, tL_starGiftUnique2, rxbVar2);
                String M03 = fi6.M0(bool2.booleanValue() ? 2131749457 : 2131749444, null);
                int i3 = bool2.booleanValue() ? 2131749456 : 2131749458;
                String n2 = s18.n(j3);
                String str2 = this.g;
                r08Var2.b1(bm.V2(fi6.a0(null, null, i3, str2, n2)), M03);
                String M04 = fi6.M0(2131749463, null);
                SpannableStringBuilder o2 = s18.o(j3);
                ctb ctbVar2 = r08Var2.U1;
                ctbVar2.g(M04, o2, null, null);
                s18.c(r08Var2, j3, s18.h(tL_starGiftUnique2), rxbVar2);
                ctbVar2.g(fi6.M0(2131749468, null), s18.l(u85Var2.b), null, null);
                s18.b(r08Var2, tL_starGiftUnique2);
                r08Var2.a1(fi6.M0(bool2.booleanValue() ? 2131749452 : 2131749455, null));
                r08Var2.Y0(fi6.M0(2131749459, null));
                r08Var2.l2 = 2131749543;
                r08Var2.Z0(u85Var2);
                r08Var2.X0(new bf(x0bVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 4), new ut7(tL_starGiftUnique2, bool2, str2, b2), new f18(context2, i2, rxbVar2, r08Var2, bool2, (byte) 2));
                r08Var2.show();
                break;
        }
    }

    public /* synthetic */ h18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, rxb rxbVar, String str, x0b x0bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = rxbVar;
        this.g = str;
        this.h = x0bVar;
    }
}
