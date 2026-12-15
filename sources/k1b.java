// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k1b implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ c28[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ k1b(t4b t4bVar, c28[] c28VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = c28VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        c28[] c28VarArr = this.c;
        t4b t4bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                c28VarArr[0].dismiss();
                Context context = t4bVar.getContext();
                int i = t4bVar.a;
                long longValue = l.longValue();
                ayb aybVar = t4bVar.H0;
                o61 o61Var = t4bVar.b2;
                Objects.requireNonNull(o61Var);
                mb7 mb7Var = new mb7(o61Var, (byte) 8);
                m41 j = t4bVar.j();
                b1b b1bVar = new b1b(t4bVar, (byte) 10);
                HashMap hashMap = w18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = w18.j(tL_starGiftUnique);
                    w18.s(context, i, updatestargiftonchainprice, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, aybVar, mb7Var, j, new l18(longValue, tL_starGiftUnique, context, i, aybVar, j2, b1bVar), null);
                    break;
                }
                break;
            default:
                c28VarArr[0].dismiss();
                Context context2 = t4bVar.getContext();
                int i2 = t4bVar.a;
                long longValue2 = l.longValue();
                ayb aybVar2 = t4bVar.H0;
                o61 o61Var2 = t4bVar.b2;
                Objects.requireNonNull(o61Var2);
                mb7 mb7Var2 = new mb7(o61Var2, (byte) 8);
                m41 j3 = t4bVar.j();
                b1b b1bVar2 = new b1b(t4bVar, (byte) 11);
                HashMap hashMap2 = w18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    w18.s(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, aybVar2, mb7Var2, j3, new l18(tL_starGiftUnique2, longValue2, context2, i2, aybVar2, w18.j(tL_starGiftUnique2), b1bVar2), null);
                    break;
                }
                break;
        }
    }
}
