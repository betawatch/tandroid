// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es3 implements xfe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ es3(hs3 hs3Var, boolean[] zArr, long j, fs3 fs3Var) {
        this.c = hs3Var;
        this.d = zArr;
        this.b = j;
        this.e = fs3Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                fs3 fs3Var = (fs3) obj3;
                ckc ckcVar = (ckc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((hs3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (ckcVar != null && (tL_textWithEntities = ckcVar.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        an.i3(new tj3(fs3Var, ckcVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        fs3Var.d(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                c57 c57Var = (c57) obj4;
                j2c j2cVar = (j2c) obj5;
                j2c j2cVar2 = (j2c) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    lk4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    c57Var.l();
                    if (c57.k((j2c) c57Var.u1.f(j), j2cVar)) {
                        c57Var.H1(j, j2cVar2);
                        break;
                    }
                }
                break;
            case 2:
                hdb hdbVar = (hdb) obj4;
                df dfVar = (df) obj5;
                a85 a85Var = (a85) obj3;
                inc incVar = (inc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (incVar != null) {
                    z46 z46Var = new z46(hdbVar, new boolean[1], dfVar, a85Var, this.b, incVar);
                    oma omaVar = new oma((Object) new Runnable[]{c.F(hdbVar.a).l(incVar, new pm7(omaVar, z46Var, (byte) 13))}, (Object) z46Var, (byte) 28);
                    an.i3(omaVar, 5000L);
                    break;
                } else {
                    dfVar.dismiss();
                    new w51(a85Var.c, hdbVar.K0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                fn7 fn7Var = (fn7) obj4;
                m6f m6fVar = (m6f) obj3;
                rjc rjcVar = (rjc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    an.r(fn7Var);
                    if (rjcVar == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        m6fVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        m6fVar.b(0, g6f.C(rjcVar.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ es3(c57 c57Var, long j, j2c j2cVar, j2c j2cVar2) {
        this.c = c57Var;
        this.b = j;
        this.d = j2cVar;
        this.e = j2cVar2;
    }

    public /* synthetic */ es3(hdb hdbVar, df dfVar, a85 a85Var, long j) {
        this.c = hdbVar;
        this.d = dfVar;
        this.e = a85Var;
        this.b = j;
    }

    public /* synthetic */ es3(boolean[] zArr, fn7 fn7Var, m6f m6fVar, long j) {
        this.d = zArr;
        this.c = fn7Var;
        this.e = m6fVar;
        this.b = j;
    }
}
