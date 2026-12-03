// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kxa implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ ny7[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ kxa(q0b q0bVar, ny7[] ny7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = ny7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        ny7[] ny7VarArr = this.c;
        q0b q0bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                ny7VarArr[0].dismiss();
                Context context = q0bVar.getContext();
                int i = q0bVar.a;
                long longValue = l.longValue();
                stb stbVar = q0bVar.H0;
                b61 b61Var = q0bVar.b2;
                Objects.requireNonNull(b61Var);
                lm7 lm7Var = new lm7(b61Var, (byte) 7);
                c41 j = q0bVar.j();
                bxa bxaVar = new bxa(q0bVar, (byte) 11);
                HashMap hashMap = gy7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = gy7.i(tL_starGiftUnique);
                    gy7.q(context, i, updatestargiftonchainprice, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, stbVar, lm7Var, j, new ux7(longValue, tL_starGiftUnique, context, i, stbVar, i2, bxaVar));
                    break;
                }
                break;
            default:
                ny7VarArr[0].dismiss();
                Context context2 = q0bVar.getContext();
                int i3 = q0bVar.a;
                long longValue2 = l.longValue();
                stb stbVar2 = q0bVar.H0;
                b61 b61Var2 = q0bVar.b2;
                Objects.requireNonNull(b61Var2);
                lm7 lm7Var2 = new lm7(b61Var2, (byte) 7);
                c41 j2 = q0bVar.j();
                bxa bxaVar2 = new bxa(q0bVar, (byte) 9);
                HashMap hashMap2 = gy7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    gy7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, stbVar2, lm7Var2, j2, new ux7(tL_starGiftUnique2, longValue2, context2, i3, stbVar2, gy7.i(tL_starGiftUnique2), bxaVar2));
                    break;
                }
                break;
        }
    }
}
