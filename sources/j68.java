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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j68 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ j68(p pVar, byte b) {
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
                pVar.i0();
                break;
            case 1:
                pVar.f[0].requestFocus();
                gl.F3(pVar.f[0]);
                break;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.M0(null);
                    break;
                }
                break;
            case 3:
                p pVar2 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar2.d1 = pVar.d1;
                pVar2.e1 = pVar.e1;
                pVar2.U = new s68(pVar);
                pVar.presentFragment(pVar2);
                break;
            case 4:
                p pVar3 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar3.d1 = pVar.d1;
                pVar3.e1 = pVar.e1;
                pVar3.U = new t68(pVar);
                pVar.presentFragment(pVar3);
                break;
            case 5:
                p pVar4 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar4.d1 = pVar.d1;
                pVar4.e1 = pVar.e1;
                pVar4.U = new u68(pVar);
                pVar.presentFragment(pVar4);
                break;
            case 6:
                p pVar5 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar5.d1 = pVar.d1;
                pVar5.e1 = pVar.e1;
                pVar5.U = new v68(pVar);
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
                pVar.p0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = ue6.M0(2131743582, null);
                if (pVar.b0.has_secure_values) {
                    StringBuilder l = m00.l(M0, "\n\n");
                    l.append(ue6.M0(2131743583, null));
                    M0 = l.toString();
                }
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ue6.M0(2131743581, null);
                alertDialog$Builder.j(ue6.M0(2131751392, null), new l68(pVar, (byte) 3));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                pVar.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, pVar.Z0);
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
                    a79[] a79VarArr = pVar.h;
                    if (i >= a79VarArr.length) {
                        break;
                    } else {
                        a79VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                pVar.Q.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject d0 = p.d0();
                    if (pVar.L0 == null || pVar.N0 != null) {
                        d0.put("tokenizationSpecification", new bj7(pVar, (byte) 4));
                    } else {
                        d0.put("tokenizationSpecification", new bj7(pVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(d0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.D0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.H0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.g0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.M0)) {
                        jSONObject.put("countryCode", pVar.M0);
                    }
                    jSONObject.put("currencyCode", pVar.D0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.q0));
                    String jSONObject2 = put.toString();
                    f68 f68Var = new f68();
                    f68Var.r = true;
                    x1f.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    f68Var.s = jSONObject2;
                    nc4 nc4Var = pVar.e;
                    nc4Var.getClass();
                    apb b2 = bpb.b();
                    b2.a = new ru8(f68Var, (byte) 28);
                    b2.c = new ga4[]{wud.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    x70.a(nc4Var.e(1, b2.a()), pVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    zd4.g(e, true);
                }
        }
    }
}
