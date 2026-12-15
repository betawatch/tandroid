// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ qa8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.w0 = false;
                pVar.j0();
                break;
            case 1:
                pVar.f[0].requestFocus();
                bm.H3(pVar.f[0]);
                break;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.N0(null);
                    break;
                }
                break;
            case 3:
                p pVar2 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar2.d1 = pVar.d1;
                pVar2.e1 = pVar.e1;
                pVar2.U = new za8(pVar);
                pVar.presentFragment(pVar2);
                break;
            case 4:
                p pVar3 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar3.d1 = pVar.d1;
                pVar3.e1 = pVar.e1;
                pVar3.U = new ab8(pVar);
                pVar.presentFragment(pVar3);
                break;
            case 5:
                p pVar4 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar4.d1 = pVar.d1;
                pVar4.e1 = pVar.e1;
                pVar4.U = new bb8(pVar);
                pVar.presentFragment(pVar4);
                break;
            case 6:
                p pVar5 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar5.d1 = pVar.d1;
                pVar5.e1 = pVar.e1;
                pVar5.U = new cb8(pVar);
                pVar.presentFragment(pVar5);
                break;
            case 7:
                if (!pVar.Q0) {
                    boolean z = !pVar.G;
                    pVar.G = z;
                    pVar.W.setChecked(z);
                    pVar.X.a(pVar.G, true);
                    break;
                }
                break;
            case 8:
                pVar.q0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = ii6.M0(2131743498, null);
                if (pVar.b0.has_secure_values) {
                    StringBuilder m = o40.m(M0, "\n\n");
                    m.append(ii6.M0(2131743499, null));
                    M0 = m.toString();
                }
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = ii6.M0(2131743497, null);
                alertDialog$Builder.j(ii6.M0(2131751394, null), new sa8(pVar, (byte) 3));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                pVar.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, pVar.Z0);
                    break;
                }
                break;
            case 10:
                boolean z2 = !pVar.U0;
                pVar.U0 = z2;
                pVar.M.setChecked(z2);
                break;
            case 11:
                boolean z3 = !pVar.V0;
                pVar.V0 = z3;
                pVar.M.setChecked(z3);
                break;
            case 12:
                boolean z4 = !pVar.V0;
                pVar.V0 = z4;
                pVar.M.setChecked(z4);
                break;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    lb9[] lb9VarArr = pVar.h;
                    if (i >= lb9VarArr.length) {
                        break;
                    } else {
                        lb9VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                pVar.Q.setClickable(false);
                try {
                    byte b2 = 2;
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject e0 = p.e0();
                    if (pVar.L0 == null || pVar.N0 != null) {
                        e0.put("tokenizationSpecification", new gm7(pVar, (byte) 4));
                    } else {
                        e0.put("tokenizationSpecification", new gm7(pVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(e0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.D0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.H0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.h0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.M0)) {
                        jSONObject.put("countryCode", pVar.M0);
                    }
                    jSONObject.put("currencyCode", pVar.D0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.q0));
                    String jSONObject2 = put.toString();
                    ma8 ma8Var = new ma8();
                    ma8Var.r = true;
                    l7f.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    ma8Var.s = jSONObject2;
                    qe4 qe4Var = pVar.e;
                    qe4Var.getClass();
                    aub b3 = bub.b();
                    b3.a = new cjd(ma8Var, b2);
                    b3.c = new yb4[]{f0e.a};
                    b3.b = true;
                    b3.d = (char) 23707;
                    w80.a(qe4Var.e(1, b3.a()), pVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    cg4.g(e, true);
                }
        }
    }
}
