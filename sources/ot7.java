// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot7 implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ave d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ot7(Context context, int i, dcc dccVar, jrd jrdVar, x55 x55Var, ave aveVar, d41 d41Var) {
        this.b = context;
        this.c = i;
        this.e = dccVar;
        this.f = jrdVar;
        this.g = x55Var;
        this.d = aveVar;
        this.h = d41Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                bf bfVar = new bf(3, null, this.b);
                bfVar.r(200L);
                u7e u7eVar = new u7e();
                ((String[]) obj4)[0] = str;
                u7eVar.match_code = str;
                u7eVar.url = ((lee) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(u7eVar, new mc((byte) 0), new pv0(bfVar, (c75) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final dcc dccVar = (dcc) obj4;
                jrd jrdVar = (jrd) tLObject;
                final x55 x55Var = (x55) obj3;
                final d41 d41Var = (d41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = jrdVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, dccVar.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = md6.a0(null, null, 2131749411, ww7.n(j), ww7.n(max));
                } else {
                    b = 0;
                    a0 = md6.a0(null, null, 2131749409, ww7.n(max));
                }
                SpannableStringBuilder X2 = pm.X2(a0);
                if (j > 0) {
                    String n = ww7.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = md6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = md6.M0(2131749413, null);
                }
                ybd ybdVar = new ybd();
                ybdVar.offer_address = dccVar.offer_address;
                int i = ybdVar.flags;
                ybdVar.flags = i | 2;
                ybdVar.price = dccVar.amount;
                ybdVar.refund_amount = max;
                long j2 = jrdVar.fine;
                if (j2 > 0) {
                    ybdVar.flags = i | 6;
                    ybdVar.fine = j2;
                }
                cwc cwcVar = dccVar.gift;
                x55Var.h = ybdVar;
                x55Var.i = cwcVar;
                final long j3 = dccVar.offer_id;
                final boolean[] zArr = new boolean[1];
                ew7.j(j3, Long.MAX_VALUE);
                final ave aveVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, aveVar, context);
                zv7 zv7Var = new zv7(zArr, j3, b3);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.setOnDismissListener(zv7Var);
                bfVar2.V = md6.M0(2131749407, null);
                bfVar2.X = X2;
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new te() { // from class: aw7
                    @Override // te
                    public final void r(bf bfVar3, int i3) {
                        x55 x55Var2 = x55Var;
                        long j4 = x55Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        ave aveVar2 = aveVar;
                        if (vv7.U0(context2, i4, aveVar2, j4, 2131749476)) {
                            o11 h = bfVar3.h(i3, true, true);
                            h.d();
                            uv7 uv7Var = new uv7(new boolean[1], h, bfVar3, (byte) 1);
                            zArr[0] = true;
                            HashSet hashSet = ew7.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            ew7.j(j5, 300000L);
                            c.F(i4).w0(x55Var2, new tg1(j5, uv7Var, context2, i4, aveVar2, d41Var), new rbf((Object) uv7Var, j5, (TLObject) dccVar, (byte) 5), new uu(j5, uv7Var, (byte) 23));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ ot7(Context context, String[] strArr, lee leeVar, int i, c75 c75Var, String str, ave aveVar) {
        this.b = context;
        this.e = strArr;
        this.f = leeVar;
        this.c = i;
        this.g = c75Var;
        this.h = str;
        this.d = aveVar;
    }
}
