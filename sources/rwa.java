// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rwa implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ xx7[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ rwa(xza xzaVar, xx7[] xx7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = xx7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        xx7[] xx7VarArr = this.c;
        xza xzaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                xx7VarArr[0].dismiss();
                Context context = xzaVar.getContext();
                int i = xzaVar.a;
                long longValue = l.longValue();
                atb atbVar = xzaVar.H0;
                o51 o51Var = xzaVar.b2;
                Objects.requireNonNull(o51Var);
                vl7 vl7Var = new vl7(o51Var, (byte) 7);
                p31 j = xzaVar.j();
                iwa iwaVar = new iwa(xzaVar, (byte) 11);
                HashMap hashMap = qx7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = qx7.i(tL_starGiftUnique);
                    qx7.q(context, i, updatestargiftonchainprice, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, atbVar, vl7Var, j, new ex7(longValue, tL_starGiftUnique, context, i, atbVar, i2, iwaVar));
                    break;
                }
                break;
            default:
                xx7VarArr[0].dismiss();
                Context context2 = xzaVar.getContext();
                int i3 = xzaVar.a;
                long longValue2 = l.longValue();
                atb atbVar2 = xzaVar.H0;
                o51 o51Var2 = xzaVar.b2;
                Objects.requireNonNull(o51Var2);
                vl7 vl7Var2 = new vl7(o51Var2, (byte) 7);
                p31 j2 = xzaVar.j();
                iwa iwaVar2 = new iwa(xzaVar, (byte) 9);
                HashMap hashMap2 = qx7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    qx7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, atbVar2, vl7Var2, j2, new ex7(tL_starGiftUnique2, longValue2, context2, i3, atbVar2, qx7.i(tL_starGiftUnique2), iwaVar2));
                    break;
                }
                break;
        }
    }
}
