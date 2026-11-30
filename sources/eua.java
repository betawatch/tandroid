// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eua implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ lv7[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ eua(kxa kxaVar, lv7[] lv7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = lv7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        lv7[] lv7VarArr = this.c;
        kxa kxaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                lv7VarArr[0].dismiss();
                Context context = kxaVar.getContext();
                int i = kxaVar.a;
                long longValue = l.longValue();
                kqb kqbVar = kxaVar.J0;
                d51 d51Var = kxaVar.f2;
                Objects.requireNonNull(d51Var);
                sj7 sj7Var = new sj7(d51Var, (byte) 7);
                e31 j = kxaVar.j();
                vta vtaVar = new vta(kxaVar, (byte) 11);
                HashMap hashMap = ev7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = ev7.i(tL_starGiftUnique);
                    ev7.q(context, i, updatestargiftonchainprice, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, kqbVar, sj7Var, j, new ru7(longValue, tL_starGiftUnique, context, i, kqbVar, i2, vtaVar));
                    break;
                }
                break;
            default:
                lv7VarArr[0].dismiss();
                Context context2 = kxaVar.getContext();
                int i3 = kxaVar.a;
                long longValue2 = l.longValue();
                kqb kqbVar2 = kxaVar.J0;
                d51 d51Var2 = kxaVar.f2;
                Objects.requireNonNull(d51Var2);
                sj7 sj7Var2 = new sj7(d51Var2, (byte) 7);
                e31 j2 = kxaVar.j();
                vta vtaVar2 = new vta(kxaVar, (byte) 9);
                HashMap hashMap2 = ev7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    ev7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, kqbVar2, sj7Var2, j2, new ru7(tL_starGiftUnique2, longValue2, context2, i3, kqbVar2, ev7.i(tL_starGiftUnique2), vtaVar2));
                    break;
                }
                break;
        }
    }
}
