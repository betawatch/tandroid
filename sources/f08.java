// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f08 implements qkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ewb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ f08(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ewb ewbVar, String str, nza nzaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = ewbVar;
        this.g = str;
        this.h = nzaVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                nza nzaVar = (nza) runnable;
                e85 e85Var = (e85) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                ik ikVar = ik.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(ikVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                e85Var.h = walletonchaingiftactionchangeprice;
                e85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                ewb ewbVar = this.f;
                sz7 sz7Var = new sz7(context, i, tL_starGiftUnique, ewbVar);
                String M0 = jh6.M0(2131750217, null);
                String n = q08.n(j2);
                String str = this.g;
                sz7Var.b1(am.V2(jh6.a0(null, null, 2131749593, str, n)), M0);
                String M02 = jh6.M0(2131749472, null);
                SpannableStringBuilder o = q08.o(j2);
                qrb qrbVar = sz7Var.U1;
                qrbVar.g(M02, o, null, null);
                q08.c(sz7Var, j2, q08.h(tL_starGiftUnique), ewbVar);
                qrbVar.g(jh6.M0(2131749477, null), q08.l(e85Var.b), null, null);
                sz7Var.Y0(jh6.M0(2131750217, null));
                sz7Var.l2 = 2131749552;
                sz7Var.Z0(e85Var);
                sz7Var.X0(new f00((Object) nzaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new vcc((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new h08(context, i, ewbVar, sz7Var, bool, (byte) 2));
                sz7Var.show();
                break;
            default:
                nza nzaVar2 = (nza) runnable;
                e85 e85Var2 = (e85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                e85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                e85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                ewb ewbVar2 = this.f;
                sz7 sz7Var2 = new sz7(context2, i2, tL_starGiftUnique2, ewbVar2);
                String M03 = jh6.M0(bool2.booleanValue() ? 2131749466 : 2131749453, null);
                int i3 = bool2.booleanValue() ? 2131749465 : 2131749467;
                String n2 = q08.n(j3);
                String str2 = this.g;
                sz7Var2.b1(am.V2(jh6.a0(null, null, i3, str2, n2)), M03);
                String M04 = jh6.M0(2131749472, null);
                SpannableStringBuilder o2 = q08.o(j3);
                qrb qrbVar2 = sz7Var2.U1;
                qrbVar2.g(M04, o2, null, null);
                q08.c(sz7Var2, j3, q08.h(tL_starGiftUnique2), ewbVar2);
                qrbVar2.g(jh6.M0(2131749477, null), q08.l(e85Var2.b), null, null);
                q08.b(sz7Var2, tL_starGiftUnique2);
                sz7Var2.a1(jh6.M0(bool2.booleanValue() ? 2131749461 : 2131749464, null));
                sz7Var2.Y0(jh6.M0(2131749468, null));
                sz7Var2.l2 = 2131749552;
                sz7Var2.Z0(e85Var2);
                sz7Var2.X0(new af(nzaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new xs7(tL_starGiftUnique2, bool2, str2, b2), new h08(context2, i2, ewbVar2, sz7Var2, bool2, (byte) 3));
                sz7Var2.show();
                break;
        }
    }

    public /* synthetic */ f08(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, ewb ewbVar, String str, nza nzaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = ewbVar;
        this.g = str;
        this.h = nzaVar;
    }
}
