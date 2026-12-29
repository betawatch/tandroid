// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class r1b implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ b48[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ r1b(v4b v4bVar, b48[] b48VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = b48VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        b48[] b48VarArr = this.c;
        v4b v4bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                b48VarArr[0].dismiss();
                Context context = v4bVar.getContext();
                int i = v4bVar.a;
                long longValue = l.longValue();
                ule uleVar = v4bVar.K0;
                w61 w61Var = v4bVar.e2;
                Objects.requireNonNull(w61Var);
                mc7 mc7Var = new mc7(w61Var, (byte) 8);
                v41 i2 = v4bVar.i();
                f1b f1bVar = new f1b(v4bVar, (byte) 11);
                HashMap hashMap = v38.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    bae baeVar = new bae();
                    baeVar.slug = tL_starGiftUnique.slug;
                    baeVar.amount = longValue;
                    String j = v38.j(tL_starGiftUnique);
                    v38.s(context, i, baeVar, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, uleVar, mc7Var, i2, new k38(longValue, tL_starGiftUnique, context, i, uleVar, j, f1bVar), null);
                    break;
                }
                break;
            default:
                b48VarArr[0].dismiss();
                Context context2 = v4bVar.getContext();
                int i3 = v4bVar.a;
                long longValue2 = l.longValue();
                ule uleVar2 = v4bVar.K0;
                w61 w61Var2 = v4bVar.e2;
                Objects.requireNonNull(w61Var2);
                mc7 mc7Var2 = new mc7(w61Var2, (byte) 8);
                v41 i4 = v4bVar.i();
                f1b f1bVar2 = new f1b(v4bVar, (byte) 9);
                HashMap hashMap2 = v38.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    bae baeVar2 = new bae();
                    baeVar2.slug = tL_starGiftUnique2.slug;
                    baeVar2.amount = longValue2;
                    v38.s(context2, i3, baeVar2, Boolean.TRUE, uleVar2, mc7Var2, i4, new k38(tL_starGiftUnique2, longValue2, context2, i3, uleVar2, v38.j(tL_starGiftUnique2), f1bVar2), null);
                    break;
                }
                break;
        }
    }
}
