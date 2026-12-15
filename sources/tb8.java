// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb8 implements qmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tb8(uc8 uc8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, rb8 rb8Var) {
        this.e = uc8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = rb8Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((uc8) obj5).H0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (rb8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                dm9 dm9Var = (dm9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    r3b r3bVar = new r3b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = dm9Var.getContext();
                    rxb rxbVar = dm9Var.H0;
                    int i = dm9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = a37.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new t3b(context, rxbVar, tL_starGiftUnique, r3bVar, i, j, m, true, new wz4(dm9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((p4b) obj5).f1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (r25) obj2);
                break;
        }
    }

    public /* synthetic */ tb8(dm9 dm9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = dm9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ tb8(p4b p4bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, r25 r25Var) {
        this.e = p4bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = r25Var;
    }
}
