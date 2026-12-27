// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ qh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.z0 = false;
                pVar.q0();
                break;
            case 1:
                pVar.f[0].requestFocus();
                an.J3(pVar.f[0]);
                break;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.U0(null);
                    break;
                }
                break;
            case 3:
                p pVar2 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar2.g1 = pVar.g1;
                pVar2.h1 = pVar.h1;
                pVar2.X = new yh8(pVar);
                pVar.presentFragment(pVar2);
                break;
            case 4:
                p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar3.g1 = pVar.g1;
                pVar3.h1 = pVar.h1;
                pVar3.X = new zh8(pVar);
                pVar.presentFragment(pVar3);
                break;
            case 5:
                p pVar4 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar4.g1 = pVar.g1;
                pVar4.h1 = pVar.h1;
                pVar4.X = new ai8(pVar);
                pVar.presentFragment(pVar4);
                break;
            case 6:
                p pVar5 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar5.g1 = pVar.g1;
                pVar5.h1 = pVar.h1;
                pVar5.X = new bi8(pVar);
                pVar.presentFragment(pVar5);
                break;
            case 7:
                if (!pVar.T0) {
                    boolean z = !pVar.J;
                    pVar.J = z;
                    pVar.Z.setChecked(z);
                    pVar.a0.a(pVar.J, true);
                    break;
                }
                break;
            case 8:
                pVar.x0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = oo6.M0(2131743389, null);
                if (pVar.e0.has_secure_values) {
                    StringBuilder l = w50.l(M0, "\n\n");
                    l.append(oo6.M0(2131743390, null));
                    M0 = l.toString();
                }
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = oo6.M0(2131743388, null);
                alertDialog$Builder.j(oo6.M0(2131751358, null), new sh8(pVar, (byte) 3));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                pVar.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, pVar.c1);
                    break;
                }
                break;
            case 10:
                boolean z2 = !pVar.X0;
                pVar.X0 = z2;
                pVar.P.setChecked(z2);
                break;
            case 11:
                boolean z3 = !pVar.Y0;
                pVar.Y0 = z3;
                pVar.P.setChecked(z3);
                break;
            case 12:
                boolean z4 = !pVar.Y0;
                pVar.Y0 = z4;
                pVar.P.setChecked(z4);
                break;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    xi9[] xi9VarArr = pVar.h;
                    if (i >= xi9VarArr.length) {
                        break;
                    } else {
                        xi9VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                pVar.T.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject l0 = p.l0();
                    if (pVar.O0 == null || pVar.Q0 != null) {
                        l0.put("tokenizationSpecification", new ts7(pVar, (byte) 4));
                    } else {
                        l0.put("tokenizationSpecification", new ts7(pVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(l0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.G0.invoice.prices);
                    m7c m7cVar = pVar.K0;
                    if (m7cVar != null) {
                        arrayList.addAll(m7cVar.prices);
                    }
                    jSONObject.put("totalPrice", pVar.o0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.P0)) {
                        jSONObject.put("countryCode", pVar.P0);
                    }
                    jSONObject.put("currencyCode", pVar.G0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.t0));
                    String jSONObject2 = put.toString();
                    mh8 mh8Var = new mh8();
                    mh8Var.r = true;
                    t2h.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    mh8Var.s = jSONObject2;
                    zi4 zi4Var = pVar.e;
                    zi4Var.getClass();
                    bmd b2 = cmd.b();
                    b2.a = new hde(mh8Var, (byte) 7);
                    b2.c = new hg4[]{jvf.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    fa0.a(zi4Var.e(1, b2.a()), pVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    lk4.g(e, true);
                }
        }
    }
}
