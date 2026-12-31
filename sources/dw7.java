// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw7 implements yjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wue d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ dw7(Context context, int i, idc idcVar, erd erdVar, t75 t75Var, wue wueVar, j41 j41Var) {
        this.b = context;
        this.c = i;
        this.e = idcVar;
        this.f = erdVar;
        this.g = t75Var;
        this.d = wueVar;
        this.h = j41Var;
    }

    @Override // yjf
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
                p7e p7eVar = new p7e();
                ((String[]) obj4)[0] = str;
                p7eVar.match_code = str;
                p7eVar.url = ((fee) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(p7eVar, new mc((byte) 0), new tv0(bfVar, (y85) obj3, (String) obj2, this.d, (byte) 14));
                break;
            default:
                final idc idcVar = (idc) obj4;
                erd erdVar = (erd) tLObject;
                final t75 t75Var = (t75) obj3;
                final j41 j41Var = (j41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = erdVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, idcVar.amount - j);
                if (j > 0) {
                    b = 0;
                    a0 = rf6.a0(null, null, 2131749411, mz7.n(j), mz7.n(max));
                } else {
                    b = 0;
                    a0 = rf6.a0(null, null, 2131749409, mz7.n(max));
                }
                SpannableStringBuilder X2 = pm.X2(a0);
                if (j > 0) {
                    String n = mz7.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = rf6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = rf6.M0(2131749413, null);
                }
                ubd ubdVar = new ubd();
                ubdVar.offer_address = idcVar.offer_address;
                int i = ubdVar.flags;
                ubdVar.flags = i | 2;
                ubdVar.price = idcVar.amount;
                ubdVar.refund_amount = max;
                long j2 = erdVar.fine;
                if (j2 > 0) {
                    ubdVar.flags = i | 6;
                    ubdVar.fine = j2;
                }
                fwc fwcVar = idcVar.gift;
                t75Var.h = ubdVar;
                t75Var.i = fwcVar;
                final long j3 = idcVar.offer_id;
                final boolean[] zArr = new boolean[1];
                uy7.j(j3, Long.MAX_VALUE);
                final wue wueVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, wueVar, context);
                py7 py7Var = new py7(zArr, j3, b3);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.setOnDismissListener(py7Var);
                bfVar2.V = rf6.M0(2131749407, null);
                bfVar2.X = X2;
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                final int i2 = this.c;
                alertDialog$Builder.j(M0, new te() { // from class: qy7
                    @Override // te
                    public final void q(bf bfVar3, int i3) {
                        t75 t75Var2 = t75Var;
                        long j4 = t75Var2.b + longValue;
                        Context context2 = context;
                        int i4 = i2;
                        wue wueVar2 = wueVar;
                        if (ly7.U0(context2, i4, wueVar2, j4, 2131749476)) {
                            t11 h = bfVar3.h(i3, true, true);
                            h.d();
                            ky7 ky7Var = new ky7(new boolean[1], h, bfVar3, (byte) 1);
                            zArr[0] = true;
                            HashSet hashSet = uy7.b;
                            long j5 = j3;
                            hashSet.add(Long.valueOf(j5));
                            uy7.j(j5, 300000L);
                            c.F(i4).w0(t75Var2, new zg1(j5, ky7Var, context2, i4, wueVar2, j41Var), new qbf(ky7Var, j5, idcVar, (byte) 5), new uu(j5, ky7Var, (byte) 23));
                        }
                    }
                });
                alertDialog$Builder.o();
                break;
        }
    }

    public /* synthetic */ dw7(Context context, String[] strArr, fee feeVar, int i, y85 y85Var, String str, wue wueVar) {
        this.b = context;
        this.e = strArr;
        this.f = feeVar;
        this.c = i;
        this.g = y85Var;
        this.h = str;
        this.d = wueVar;
    }
}
