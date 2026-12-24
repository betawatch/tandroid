// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od8 implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ od8(oe8 oe8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, md8 md8Var) {
        this.e = oe8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = md8Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((oe8) obj5).H0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (md8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                go9 go9Var = (go9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    r5b r5bVar = new r5b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = go9Var.getContext();
                    k0c k0cVar = go9Var.H0;
                    int i = go9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = j47.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new t5b(context, k0cVar, tL_starGiftUnique, r5bVar, i, j, m, true, new f05(go9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((o6b) obj5).i1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (r11) obj, (e35) obj2);
                break;
        }
    }

    public /* synthetic */ od8(go9 go9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = go9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ od8(o6b o6bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, e35 e35Var) {
        this.e = o6bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = e35Var;
    }
}
