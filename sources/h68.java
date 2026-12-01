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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h68 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ h68(p pVar, byte b) {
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
                pVar.h0();
                break;
            case 1:
                pVar.f[0].requestFocus();
                gl.F3(pVar.f[0]);
                break;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.L0(null);
                    break;
                }
                break;
            case 3:
                p pVar2 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar2.d1 = pVar.d1;
                pVar2.e1 = pVar.e1;
                pVar2.U = new q68(pVar);
                pVar.presentFragment(pVar2);
                break;
            case 4:
                p pVar3 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar3.d1 = pVar.d1;
                pVar3.e1 = pVar.e1;
                pVar3.U = new r68(pVar);
                pVar.presentFragment(pVar3);
                break;
            case 5:
                p pVar4 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar4.d1 = pVar.d1;
                pVar4.e1 = pVar.e1;
                pVar4.U = new s68(pVar);
                pVar.presentFragment(pVar4);
                break;
            case 6:
                p pVar5 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar5.d1 = pVar.d1;
                pVar5.e1 = pVar.e1;
                pVar5.U = new t68(pVar);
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
                pVar.o0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = ve6.M0(2131743587, null);
                if (pVar.b0.has_secure_values) {
                    StringBuilder l = m00.l(M0, "\n\n");
                    l.append(ve6.M0(2131743588, null));
                    M0 = l.toString();
                }
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ve6.M0(2131743586, null);
                alertDialog$Builder.j(ve6.M0(2131751392, null), new j68(pVar, (byte) 3));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                pVar.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, pVar.Z0);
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
                    y69[] y69VarArr = pVar.h;
                    if (i >= y69VarArr.length) {
                        break;
                    } else {
                        y69VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                pVar.Q.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject c0 = p.c0();
                    if (pVar.L0 == null || pVar.N0 != null) {
                        c0.put("tokenizationSpecification", new bj7(pVar, (byte) 4));
                    } else {
                        c0.put("tokenizationSpecification", new bj7(pVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(c0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.D0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.H0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.f0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.M0)) {
                        jSONObject.put("countryCode", pVar.M0);
                    }
                    jSONObject.put("currencyCode", pVar.D0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.q0));
                    String jSONObject2 = put.toString();
                    d68 d68Var = new d68();
                    d68Var.r = true;
                    w1f.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    d68Var.s = jSONObject2;
                    oc4 oc4Var = pVar.e;
                    oc4Var.getClass();
                    zob b2 = apb.b();
                    b2.a = new qu8(d68Var, (byte) 28);
                    b2.c = new ha4[]{vud.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    x70.a(oc4Var.e(1, b2.a()), pVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    ae4.g(e, true);
                }
        }
    }
}
