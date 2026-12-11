// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra8 implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ra8(sb8 sb8Var, ik ikVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, pa8 pa8Var) {
        this.e = sb8Var;
        this.b = ikVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = pa8Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((sb8) obj5).H0((ik) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (pa8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                al9 al9Var = (al9) obj5;
                ik ikVar = (ik) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((ce) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    f2b f2bVar = new f2b(ikVar, tL_payments_paymentFormStarGift);
                    Context context = al9Var.getContext();
                    ewb ewbVar = al9Var.H0;
                    int i = al9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = xz6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new h2b(context, ewbVar, tL_starGiftUnique, f2bVar, i, j, m, true, new iz4(al9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((d3b) obj5).f1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (d25) obj2);
                break;
        }
    }

    public /* synthetic */ ra8(al9 al9Var, ce ceVar, ik ikVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = al9Var;
        this.f = ceVar;
        this.b = ikVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ ra8(d3b d3bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, d25 d25Var) {
        this.e = d3bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = d25Var;
    }
}
